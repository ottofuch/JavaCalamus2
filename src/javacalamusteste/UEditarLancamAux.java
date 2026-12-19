package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe de dados e controle do módulo EditarLancamAux (Java 17 LTS + Banco H2).
 * Responsável por listar, validar, incluir, alterar, excluir e totalizar registros
 * temporários armazenados na tabela Lancamaux (ex.: oriundos de importações ou manutenções),
 * de forma totalmente separada do fluxo de Lançamentos Múltiplos.
 */
public class UEditarLancamAux {

    private static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private final ULancamAux uLancamAux = new ULancamAux();
    private final ULancamentos uLancamentos = new ULancamentos();
    private final UHistoricos uHistoricos = new UHistoricos();
    private final UParamVar uParamVar = new UParamVar();

    /**
     * Resumo imutável de totalização da tabela Lancamaux usando BigDecimal.
     */
    public record TotaisAuxiliares(
            BigDecimal somaDebitos,
            BigDecimal somaCreditos,
            BigDecimal diferenca,
            int totalRegistros,
            int registrosAtivos,
            int registrosExcluidosLogicamente) {
    }

    public UEditarLancamAux() {
    }

    /**
     * Retorna todos os registros presentes na tabela Lancamaux ordenados por clave.
     */
    public List<LancamentosDados> listarTodos() throws SQLException {
        return uLancamAux.listarTodos();
    }

    /**
     * Calcula a próxima clave livre considerando simultaneamente lancamentos e Lancamaux.
     */
    public long calcularProximaClave() {
        return uLancamentos.calcularProximaClave();
    }

    /**
     * Busca uma conta analítica/cadastrada pelo código reduzido.
     */
    public PlanoContasDados buscarContaPorCodigoReduzido(int codigoReduzido) {
        return uLancamentos.buscarContaPorCodigoReduzido(codigoReduzido);
    }

    /**
     * Busca uma conta pelo código de classificação.
     */
    public PlanoContasDados buscarContaPorCodigoClassificacao(String codigoClassificacao) {
        return uLancamentos.buscarContaPorCodigoClassificacao(codigoClassificacao);
    }

    /**
     * Consulta texto de histórico cadastrado.
     */
    public String obterTextoHistorico(int codHist) {
        if (codHist == 0) {
            return "-";
        }
        return uHistoricos.obterTextoDoHistorico(codHist);
    }

    public boolean historicoExiste(int codHist) {
        return codHist == 0 || (codHist > 0 && uHistoricos.verificarSeCodHistExiste(codHist) == 0);
    }

    /**
     * Valida um registro temporário de Lancamaux antes de incluir ou alterar.
     * Aceita tanto partidas simples (Débito > 0 e Crédito > 0, CNPF = 0) quanto
     * partidas múltiplas (uma conta > 0 e contrapartida = 0, CNPF != 0),
     * pois Lancamaux pode armazenar lotes importados mistos.
     */
    public List<String> validarRegistro(
            LancamentosDados dados,
            boolean inclusao,
            String periodoInicio,
            String periodoFim) {

        List<String> erros = new ArrayList<>();
        if (dados == null) {
            erros.add("Dados do registro não informados.");
            return erros;
        }

        // 1. Clave
        if (dados.getClave() <= 0) {
            erros.add("Clave deve ser um número inteiro maior que zero.");
        } else if (inclusao && uLancamAux.verificarSeClaveExiste(dados.getClave())) {
            erros.add("A Clave " + dados.getClave() + " já existe na tabela Lancamaux.");
        }

        // 2. Data + período contábil
        String erroData = ValidadorData.obterMensagemErroData(dados.getDatalancam(), "Data do Lançamento");
        if (erroData != null) {
            erros.add(erroData);
        } else {
            String dataAAAAMMDD = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
            String ini = limpar(periodoInicio);
            String fim = limpar(periodoFim);
            if (ini.isEmpty() || fim.isEmpty()) {
                ini = uParamVar.obterDataInicial();
                fim = uParamVar.obterDataFinal();
            }
            if (!ini.isEmpty() && !fim.isEmpty()
                    && !ValidadorData.isDataDentroDoPeriodo(dataAAAAMMDD, ini, fim)) {
                erros.add("A Data do Lançamento (" + ValidadorData.formatarParaExibicao(dataAAAAMMDD)
                        + ") está fora do Período Contábil vigente ("
                        + ValidadorData.formatarParaExibicao(ini) + " a "
                        + ValidadorData.formatarParaExibicao(fim) + ").");
            }
        }

        // 3. Contas Débito e Crédito (Analíticas 'A')
        int deb = dados.getDebitoreduzido();
        int cred = dados.getCreditoreduzido();

        if (deb < 0) {
            erros.add("Código Reduzido de Débito não pode ser negativo.");
        }
        if (cred < 0) {
            erros.add("Código Reduzido de Crédito não pode ser negativo.");
        }
        if (deb == 0 && cred == 0) {
            erros.add("Informe ao menos uma conta (Débito ou Crédito). Ambas não podem ser zero.");
        }
        if (deb > 0 && cred > 0 && deb == cred) {
            erros.add("A conta de Débito e a conta de Crédito não podem ser iguais.");
        }

        if (deb > 0) {
            PlanoContasDados contaDeb = buscarContaPorCodigoReduzido(deb);
            if (contaDeb == null) {
                erros.add("Conta de Débito (código reduzido " + deb + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaDeb.getTIPODECONTA())) {
                erros.add("A conta de Débito " + deb + " (" + contaDeb.getNOMEDACONTA()
                        + ") é do tipo '" + contaDeb.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        if (cred > 0) {
            PlanoContasDados contaCred = buscarContaPorCodigoReduzido(cred);
            if (contaCred == null) {
                erros.add("Conta de Crédito (código reduzido " + cred + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaCred.getTIPODECONTA())) {
                erros.add("A conta de Crédito " + cred + " (" + contaCred.getNOMEDACONTA()
                        + ") é do tipo '" + contaCred.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        // 4. Consistência CNPF vs Partida Simples/Múltipla
        long npf = dados.getNaoprimeiraformula();
        if (deb > 0 && cred > 0 && npf != 0L) {
            erros.add("Partida simples (Débito e Crédito preenchidos) deve possuir CNPF igual a 0.");
        }
        if (((deb == 0 && cred > 0) || (cred == 0 && deb > 0)) && npf == 0L) {
            erros.add("Partida múltipla (uma conta igual a 0) deve possuir CNPF diferente de 0.");
        }

        // 5. Valor
        try {
            ULancamentos.parseValorPartida(dados.getValorpartida());
        } catch (IllegalArgumentException ex) {
            erros.add(ex.getMessage());
        }

        // 6. Histórico e Complemento
        int codHist = dados.getCodigohistorico();
        if (codHist < 0) {
            erros.add("Código do Histórico não pode ser negativo.");
        } else if (codHist > 0 && !historicoExiste(codHist)) {
            erros.add("Código do Histórico " + codHist + " não encontrado na tabela de Históricos.");
        }

        String compl = limpar(dados.getComplemento());
        if (compl.length() > 70) {
            erros.add("Complemento deve ter no máximo 70 caracteres (atual: " + compl.length() + ").");
        }

        return erros;
    }

    /**
     * Inclui um novo registro temporário na tabela Lancamaux.
     */
    public int incluir(LancamentosDados dados) {
        return uLancamAux.incluirRegistro(dados);
    }

    /**
     * Atualiza um registro existente na tabela Lancamaux.
     */
    public int alterar(LancamentosDados dados) {
        return uLancamAux.alterarRegistro(dados);
    }

    /**
     * Exclui um registro temporário da tabela Lancamaux pela clave.
     */
    public int excluir(long clave) {
        return uLancamAux.excluirRegistroFisico(clave);
    }

    /**
     * Calcula os totais (Soma Débitos, Soma Créditos e Diferença) em BigDecimal
     * considerando os registros ativos (naoprimeiraformula >= 0).
     */
    public TotaisAuxiliares calcularTotais(List<LancamentosDados> registros) {
        BigDecimal somaDeb = ZERO_MOEDA;
        BigDecimal somaCred = ZERO_MOEDA;
        int ativos = 0;
        int excluidos = 0;

        if (registros != null) {
            for (LancamentosDados d : registros) {
                if (d == null) {
                    continue;
                }
                if (d.getNaoprimeiraformula() < 0L) {
                    excluidos++;
                } else {
                    ativos++;
                    somaDeb = somaDeb.add(d.getValordebito());
                    somaCred = somaCred.add(d.getValorcredito());
                }
            }
        }
        BigDecimal dif = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);
        return new TotaisAuxiliares(
                somaDeb.setScale(2, RoundingMode.HALF_UP),
                somaCred.setScale(2, RoundingMode.HALF_UP),
                dif,
                ativos + excluidos,
                ativos,
                excluidos
        );
    }

    /**
     * Consulta rápida no banco H2 pela quantidade total de linhas em Lancamaux.
     */
    public long contarRegistros() {
        String sql = "SELECT COUNT(clave) FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros em Lancamaux: " + e.getMessage());
            return 0L;
        }
    }

    public String textoDeErro(int codigo) {
        return uLancamAux.textoDeErro(codigo);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
