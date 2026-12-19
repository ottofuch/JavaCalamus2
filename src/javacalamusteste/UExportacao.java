package javacalamusteste;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Serviço centralizado de exportação de dados do Calamus 2 (Etapa 8).
 *
 * Regras oficiais:
 * - Separador de campos em todas as exportações: ponto e vírgula (';').
 * - Datas sempre tratadas como String no formato AAAAMMDD via ValidadorData.
 * - Valores monetários e numéricos tratados com BigDecimal.
 * - Acesso ao banco H2 via SelectApp.connect(), PreparedStatement e try-with-resources.
 */
public class UExportacao {

    public static final String SEPARADOR = ";";
    public static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    public static final String ARQ_PLANO_NORMAL   = "PlanCont.txt";
    public static final String ARQ_PLANO_ESPECIAL = "PlanContSaldos.txt";
    public static final String ARQ_PARAM_FIXOS    = "ParamFix.txt";
    public static final String ARQ_PARAM_VAR      = "ParamVar.txt";
    public static final String ARQ_HISTORICOS     = "Historic.txt";
    public static final String ARQ_LANCAMENTOS    = "Lancamen.txt";
    public static final String ARQ_LANCAM_AUX     = "Lancamen.txt";

    /**
     * Tipos de exportação do módulo folha Dunga.
     */
    public enum TipoDunga {
        SALDO_INICIAL(1, "Saldo Inicial", "DungInic.txt", "SALDINICDEB", "SALDINICCRED", "Saldo Inicial"),
        MOVIMENTO(2, "Movimento", "DungMov.txt", "MOVDEB", "MOVCRED", "Movimento do Periodo"),
        SALDO_FINAL(3, "Saldo Final", "DungFin.txt", "SALDFINDEB", "SALDFINCRED", "Saldo Final");

        private final int codigo;
        private final String descricao;
        private final String nomeArquivo;
        private final String colunaDebito;
        private final String colunaCredito;
        private final String complementoPadrao;

        TipoDunga(
                int codigo,
                String descricao,
                String nomeArquivo,
                String colunaDebito,
                String colunaCredito,
                String complementoPadrao) {
            this.codigo = codigo;
            this.descricao = descricao;
            this.nomeArquivo = nomeArquivo;
            this.colunaDebito = colunaDebito;
            this.colunaCredito = colunaCredito;
            this.complementoPadrao = complementoPadrao;
        }

        public int getCodigo() {
            return codigo;
        }

        public String getDescricao() {
            return descricao;
        }

        public String getNomeArquivo() {
            return nomeArquivo;
        }

        public String getColunaDebito() {
            return colunaDebito;
        }

        public String getColunaCredito() {
            return colunaCredito;
        }

        public String getComplementoPadrao() {
            return complementoPadrao;
        }

        public static TipoDunga porCodigo(int codigo) {
            return switch (codigo) {
                case 1 -> SALDO_INICIAL;
                case 2 -> MOVIMENTO;
                case 3 -> SALDO_FINAL;
                default -> null;
            };
        }
    }

    /**
     * Resultado padronizado de qualquer operação de exportação.
     */
    public record ResultadoExportacao(
            boolean sucesso,
            int codigoErro,
            String nomeArquivo,
            String caminhoCompleto,
            int quantidadeRegistros,
            BigDecimal somaDebitos,
            BigDecimal somaCreditos,
            String mensagem) {

        public BigDecimal diferenca() {
            BigDecimal d = somaDebitos == null ? ZERO_MOEDA : somaDebitos;
            BigDecimal c = somaCreditos == null ? ZERO_MOEDA : somaCreditos;
            return d.subtract(c).setScale(2, RoundingMode.HALF_UP);
        }
    }

    // ==================== 1. Exportar Plano de Contas ====================

    /**
     * Caso Normal:
     * Exporta planodecontas com os campos cadastrais (codigoreduzido, TIPODECONTA,
     * CODIGODECLASSIFICACAO, NOMEDACONTA, SALDOINICIACAO, GRAU), exportando DATAINIC e
     * DATAFIN como vazio "" e os campos SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED,
     * SALDFINDEB, SALDFINCRED e vazio como 0.0.
     */
    public ResultadoExportacao exportarPlanoDeContasCasoNormal() {
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU
                FROM planodecontas
                ORDER BY codigoreduzido
                """;
        File arquivo = new File(ARQ_PLANO_NORMAL);
        int quantidade = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(204, ARQ_PLANO_NORMAL, "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "planodecontas") < 1) {
                return falha(206, ARQ_PLANO_NORMAL, "A tabela Plano de Contas está vazia.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 BufferedWriter writer = new BufferedWriter(
                         new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                while (rs.next()) {
                    String linha = String.join(SEPARADOR,
                            String.valueOf(rs.getInt("codigoreduzido")),
                            sanitizar(PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"))),
                            sanitizar(rs.getString("CODIGODECLASSIFICACAO")),
                            sanitizar(rs.getString("NOMEDACONTA")),
                            String.valueOf(rs.getInt("SALDOINICIACAO")),
                            String.valueOf(rs.getInt("GRAU")),
                            "",     // DATAINIC vazio
                            "",     // DATAFIN vazio
                            "0.0",  // SALDINICDEB
                            "0.0",  // SALDINICCRED
                            "0.0",  // MOVDEB
                            "0.0",  // MOVCRED
                            "0.0",  // SALDFINDEB
                            "0.0",  // SALDFINCRED
                            "0.0"   // vazio
                    );
                    writer.write(linha);
                    writer.newLine();
                    quantidade++;
                }
            }
            return sucesso(ARQ_PLANO_NORMAL, arquivo.getAbsolutePath(), quantidade, ZERO_MOEDA, ZERO_MOEDA,
                    "Plano de Contas (Caso Normal) exportado com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(204, ARQ_PLANO_NORMAL, "Erro ao exportar Plano de Contas (Caso Normal): " + e.getMessage());
        }
    }

    /**
     * Caso Especial:
     * Exporta todos os campos de planodecontas com seus conteúdos reais.
     */
    public ResultadoExportacao exportarPlanoDeContasCasoEspecial() {
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                ORDER BY codigoreduzido
                """;
        File arquivo = new File(ARQ_PLANO_ESPECIAL);
        int quantidade = 0;
        BigDecimal somaFinDeb = ZERO_MOEDA;
        BigDecimal somaFinCred = ZERO_MOEDA;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(204, ARQ_PLANO_ESPECIAL, "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "planodecontas") < 1) {
                return falha(206, ARQ_PLANO_ESPECIAL, "A tabela Plano de Contas está vazia.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 BufferedWriter writer = new BufferedWriter(
                         new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                while (rs.next()) {
                    String tipo = PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"));
                    BigDecimal saldInicDeb = normalizarValor(rs.getBigDecimal("SALDINICDEB"));
                    BigDecimal saldInicCred = normalizarValor(rs.getBigDecimal("SALDINICCRED"));
                    BigDecimal movDeb = normalizarValor(rs.getBigDecimal("MOVDEB"));
                    BigDecimal movCred = normalizarValor(rs.getBigDecimal("MOVCRED"));
                    BigDecimal saldFinDeb = normalizarValor(rs.getBigDecimal("SALDFINDEB"));
                    BigDecimal saldFinCred = normalizarValor(rs.getBigDecimal("SALDFINCRED"));

                    if ("A".equals(tipo)) {
                        somaFinDeb = somaFinDeb.add(saldFinDeb);
                        somaFinCred = somaFinCred.add(saldFinCred);
                    }

                    String linha = String.join(SEPARADOR,
                            String.valueOf(rs.getInt("codigoreduzido")),
                            sanitizar(tipo),
                            sanitizar(rs.getString("CODIGODECLASSIFICACAO")),
                            sanitizar(rs.getString("NOMEDACONTA")),
                            String.valueOf(rs.getInt("SALDOINICIACAO")),
                            String.valueOf(rs.getInt("GRAU")),
                            normalizarDataAAAAMMDD(rs.getString("DATAINIC")),
                            normalizarDataAAAAMMDD(rs.getString("DATAFIN")),
                            saldInicDeb.toPlainString(),
                            saldInicCred.toPlainString(),
                            movDeb.toPlainString(),
                            movCred.toPlainString(),
                            saldFinDeb.toPlainString(),
                            saldFinCred.toPlainString()
                    );
                    writer.write(linha);
                    writer.newLine();
                    quantidade++;
                }
            }
            return sucesso(ARQ_PLANO_ESPECIAL, arquivo.getAbsolutePath(), quantidade,
                    somaFinDeb.setScale(2, RoundingMode.HALF_UP),
                    somaFinCred.setScale(2, RoundingMode.HALF_UP),
                    "Plano de Contas (Caso Especial) exportado com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(204, ARQ_PLANO_ESPECIAL, "Erro ao exportar Plano de Contas (Caso Especial): " + e.getMessage());
        }
    }

    /**
     * Exporta o conteúdo completo da tabela parametrosfixos com separador ';'.
     */
    public ResultadoExportacao exportarParametrosFixos() {
        String sql = """
                SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                       inscricaoestadual, inscricaomunicipal, juntacomercial
                FROM parametrosfixos
                """;
        File arquivo = new File(ARQ_PARAM_FIXOS);
        int quantidade = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(61, ARQ_PARAM_FIXOS, "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "parametrosfixos") < 1) {
                return falha(60, ARQ_PARAM_FIXOS, "A tabela Parâmetros Fixos está vazia.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 BufferedWriter writer = new BufferedWriter(
                         new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                while (rs.next()) {
                    String linha = String.join(SEPARADOR,
                            sanitizar(rs.getString("nomeempresa")),
                            sanitizar(rs.getString("endereco")),
                            sanitizar(rs.getString("cep")),
                            sanitizar(rs.getString("cidade")),
                            sanitizar(rs.getString("Estado")),
                            sanitizar(rs.getString("CGC")),
                            sanitizar(rs.getString("inscricaoestadual")),
                            sanitizar(rs.getString("inscricaomunicipal")),
                            sanitizar(rs.getString("juntacomercial"))
                    );
                    writer.write(linha);
                    writer.newLine();
                    quantidade++;
                }
            }
            return sucesso(ARQ_PARAM_FIXOS, arquivo.getAbsolutePath(), quantidade, ZERO_MOEDA, ZERO_MOEDA,
                    "Parâmetros Fixos exportados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(61, ARQ_PARAM_FIXOS, "Erro ao exportar Parâmetros Fixos: " + e.getMessage());
        }
    }

    /**
     * Exporta o conteúdo completo da tabela parametrosvariaveis com separador ';' e datas AAAAMMDD.
     */
    public ResultadoExportacao exportarParametrosVariaveis() {
        String sql = """
                SELECT mascara, ultimaconta, ultimohistorico, ultimaclave,
                       periodocontabilinicio, periodocontabilfim
                FROM parametrosvariaveis
                """;
        File arquivo = new File(ARQ_PARAM_VAR);
        int quantidade = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(704, ARQ_PARAM_VAR, "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "parametrosvariaveis") < 1) {
                return falha(700, ARQ_PARAM_VAR, "A tabela Parâmetros Variáveis está vazia.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 BufferedWriter writer = new BufferedWriter(
                         new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                while (rs.next()) {
                    String linha = String.join(SEPARADOR,
                            sanitizar(rs.getString("mascara")),
                            String.valueOf(rs.getInt("ultimaconta")),
                            String.valueOf(rs.getInt("ultimohistorico")),
                            String.valueOf(rs.getInt("ultimaclave")),
                            normalizarDataAAAAMMDD(rs.getString("periodocontabilinicio")),
                            normalizarDataAAAAMMDD(rs.getString("periodocontabilfim"))
                    );
                    writer.write(linha);
                    writer.newLine();
                    quantidade++;
                }
            }
            return sucesso(ARQ_PARAM_VAR, arquivo.getAbsolutePath(), quantidade, ZERO_MOEDA, ZERO_MOEDA,
                    "Parâmetros Variáveis exportados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(704, ARQ_PARAM_VAR, "Erro ao exportar Parâmetros Variáveis: " + e.getMessage());
        }
    }

    // ==================== 2. Exportar Históricos ====================

    /**
     * Exporta o conteúdo completo da tabela historicos com separador ';'.
     */
    public ResultadoExportacao exportarHistoricos() {
        String sql = "SELECT codigohistorico, textohistorico FROM historicos ORDER BY codigohistorico";
        File arquivo = new File(ARQ_HISTORICOS);
        int quantidade = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(104, ARQ_HISTORICOS, "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "historicos") < 1) {
                return falha(103, ARQ_HISTORICOS, "A tabela de Históricos está vazia.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
                 BufferedWriter writer = new BufferedWriter(
                         new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                while (rs.next()) {
                    String linha = String.join(SEPARADOR,
                            String.valueOf(rs.getInt("codigohistorico")),
                            sanitizar(rs.getString("textohistorico"))
                    );
                    writer.write(linha);
                    writer.newLine();
                    quantidade++;
                }
            }
            return sucesso(ARQ_HISTORICOS, arquivo.getAbsolutePath(), quantidade, ZERO_MOEDA, ZERO_MOEDA,
                    "Históricos exportados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(104, ARQ_HISTORICOS, "Erro ao exportar Históricos: " + e.getMessage());
        }
    }

    // ==================== 3. Exportar Lançamentos ====================

    /**
     * Exporta toda a tabela lancamentos para Lancamen.txt com separador ';' e datas AAAAMMDD.
     */
    public ResultadoExportacao exportarLancamentosTodaTabela() {
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                ORDER BY clave
                """;
        return exportarConsultaLancamentos(
                sql, null, null, null, ARQ_LANCAMENTOS,
                "A tabela de Lançamentos está vazia.",
                "Toda a tabela de Lançamentos foi exportada com sucesso.");
    }

    /**
     * Exporta os lançamentos contidos entre dataInicial e dataFinal (inclusive),
     * validando ambos os campos via ValidadorData.
     */
    public ResultadoExportacao exportarLancamentosPeriodo(String dataInicialInput, String dataFinalInput) {
        String ini = ValidadorData.paraAAAAMMDD(dataInicialInput);
        if (ini == null) {
            return falha(306, ARQ_LANCAMENTOS, "Data Inicial inválida. Use ddmmaa, ddmmaaaa, dd/mm/aaaa ou aaaammdd.");
        }
        String fim = ValidadorData.paraAAAAMMDD(dataFinalInput);
        if (fim == null) {
            return falha(306, ARQ_LANCAMENTOS, "Data Final inválida. Use ddmmaa, ddmmaaaa, dd/mm/aaaa ou aaaammdd.");
        }
        if (!ValidadorData.isPeriodoValido(ini, fim)) {
            return falha(306, ARQ_LANCAMENTOS, "Data Inicial deve ser menor ou igual à Data Final.");
        }

        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE datalancam >= ? AND datalancam <= ?
                ORDER BY clave
                """;
        return exportarConsultaLancamentos(
                sql, ini, fim, null, ARQ_LANCAMENTOS,
                "Nenhum lançamento encontrado no período de "
                        + ValidadorData.formatarParaExibicao(ini) + " a "
                        + ValidadorData.formatarParaExibicao(fim) + ".",
                "Lançamentos do período exportados com sucesso.");
    }

    /**
     * Exporta os lançamentos de um lote múltiplo identificado por CNPF (naoprimeiraformula).
     */
    public ResultadoExportacao exportarLancamentoMultiplo(long codigoCnpf) {
        if (codigoCnpf <= 0L) {
            return falha(300, ARQ_LANCAMENTOS, "Informe um código CNPF inteiro maior que zero.");
        }
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = ?
                ORDER BY clave
                """;
        return exportarConsultaLancamentos(
                sql, null, null, codigoCnpf, ARQ_LANCAMENTOS,
                "Nenhum lançamento múltiplo encontrado com o CNPF " + codigoCnpf + ".",
                "Lançamento múltiplo (CNPF " + codigoCnpf + ") exportado com sucesso.");
    }

    // ==================== 4. Exportar Dunga ====================

    public ResultadoExportacao exportarDunga(int codigoTipo, String complementoDigitado) {
        TipoDunga tipo = TipoDunga.porCodigo(codigoTipo);
        if (tipo == null) {
            return falha(204, "", "Tipo de exportação Dunga inválido: " + codigoTipo);
        }
        return exportarDunga(tipo, complementoDigitado);
    }

    /**
     * Exporta os saldos/movimentos das contas analíticas de planodecontas no formato de
     * lançamento múltiplo delimitado por ';' (DungInic.txt, DungMov.txt ou DungFin.txt),
     * pronto para renomeação e importação como abertura/movimento em outro exercício.
     */
    public ResultadoExportacao exportarDunga(TipoDunga tipo, String complementoDigitado) {
        if (tipo == null) {
            return falha(204, "", "Tipo de exportação Dunga não informado.");
        }

        String complemento = sanitizar(complementoDigitado);
        if (complemento.isEmpty()) {
            complemento = tipo.getComplementoPadrao();
        }
        if (complemento.length() > 70) {
            complemento = complemento.substring(0, 70);
        }

        UParamVar uParamVar = new UParamVar();
        String dataPadrao = (tipo == TipoDunga.SALDO_INICIAL)
                ? normalizarDataAAAAMMDD(uParamVar.obterDataInicial())
                : normalizarDataAAAAMMDD(uParamVar.obterDataFinal());

        String sql = "SELECT codigoreduzido, CODIGODECLASSIFICACAO, NOMEDACONTA, DATAINIC, DATAFIN, "
                + tipo.getColunaDebito() + " AS valdeb, "
                + tipo.getColunaCredito() + " AS valcred "
                + "FROM planodecontas "
                + "WHERE UPPER(TRIM(TIPODECONTA)) = 'A' "
                + "ORDER BY codigoreduzido";

        File arquivo = new File(tipo.getNomeArquivo());
        int quantidade = 0;
        long seqClave = 0L;
        BigDecimal somaDebitos = ZERO_MOEDA;
        BigDecimal somaCreditos = ZERO_MOEDA;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(204, tipo.getNomeArquivo(), "Não foi possível conectar ao banco H2.");
            }
            if (contarRegistros(conn, "planodecontas") < 1) {
                return falha(206, tipo.getNomeArquivo(), "A tabela Plano de Contas está vazia.");
            }

            java.util.List<String> linhas = new java.util.ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BigDecimal valDeb = normalizarValor(rs.getBigDecimal("valdeb"));
                    BigDecimal valCred = normalizarValor(rs.getBigDecimal("valcred"));
                    if (valDeb.compareTo(BigDecimal.ZERO) <= 0 && valCred.compareTo(BigDecimal.ZERO) <= 0) {
                        continue;
                    }

                    int codRed = rs.getInt("codigoreduzido");
                    String codClassif = sanitizar(rs.getString("CODIGODECLASSIFICACAO"));
                    String nomeConta = sanitizar(rs.getString("NOMEDACONTA"));

                    String dataConta = (tipo == TipoDunga.SALDO_INICIAL)
                            ? normalizarDataAAAAMMDD(rs.getString("DATAINIC"))
                            : normalizarDataAAAAMMDD(rs.getString("DATAFIN"));
                    String dataLinha = dataConta.isEmpty() ? dataPadrao : dataConta;

                    if (valDeb.compareTo(BigDecimal.ZERO) > 0) {
                        seqClave++;
                        somaDebitos = somaDebitos.add(valDeb);
                        linhas.add(montarLinhaLancamento(
                                seqClave, dataLinha,
                                codRed, codClassif,
                                0, "",
                                valDeb, ZERO_MOEDA,
                                0, complemento, 1L,
                                nomeConta, "", "-",
                                ULancamentos.formatarValorPartida(valDeb)
                        ));
                        quantidade++;
                    }
                    if (valCred.compareTo(BigDecimal.ZERO) > 0) {
                        seqClave++;
                        somaCreditos = somaCreditos.add(valCred);
                        linhas.add(montarLinhaLancamento(
                                seqClave, dataLinha,
                                0, "",
                                codRed, codClassif,
                                ZERO_MOEDA, valCred,
                                0, complemento, 1L,
                                "", nomeConta, "-",
                                ULancamentos.formatarValorPartida(valCred)
                        ));
                        quantidade++;
                    }
                }
            }

            if (quantidade == 0) {
                return falha(206, tipo.getNomeArquivo(),
                        "Nenhuma conta analítica possui valor diferente de zero em " + tipo.getDescricao() + ".");
            }

            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                for (String linha : linhas) {
                    writer.write(linha);
                    writer.newLine();
                }
            }

            return sucesso(tipo.getNomeArquivo(), arquivo.getAbsolutePath(), quantidade,
                    somaDebitos.setScale(2, RoundingMode.HALF_UP),
                    somaCreditos.setScale(2, RoundingMode.HALF_UP),
                    "Exportação Dunga (" + tipo.getDescricao() + ") concluída com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(204, tipo.getNomeArquivo(),
                    "Erro na exportação Dunga (" + tipo.getDescricao() + "): " + e.getMessage());
        }
    }

    // ==================== 5. Exportar Tabela Auxiliar (LancamAux) ====================

    /**
     * Exporta os registros momentaneamente armazenados na tabela Lancamaux com separador ';'.
     */
    public ResultadoExportacao exportarTabelaAuxiliarLancamAux() {
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM Lancamaux
                ORDER BY clave
                """;
        return exportarConsultaLancamentos(
                sql, null, null, null, ARQ_LANCAM_AUX,
                "A tabela auxiliar Lancamaux está vazia.",
                "Tabela Auxiliar de Lançamentos (Lancamaux) exportada com sucesso.");
    }

    // ==================== Utilitários Compartilhados ====================

    private ResultadoExportacao exportarConsultaLancamentos(
            String sql,
            String dataIni,
            String dataFim,
            Long cnpf,
            String nomeArquivo,
            String msgVazio,
            String msgSucesso) {

        File arquivo = new File(nomeArquivo);
        int quantidade = 0;
        BigDecimal somaDebitos = ZERO_MOEDA;
        BigDecimal somaCreditos = ZERO_MOEDA;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(304, nomeArquivo, "Não foi possível conectar ao banco H2.");
            }
            java.util.List<String> linhas = new java.util.ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (dataIni != null && dataFim != null) {
                    ps.setString(1, dataIni);
                    ps.setString(2, dataFim);
                } else if (cnpf != null) {
                    ps.setLong(1, cnpf);
                }
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        BigDecimal vDeb = normalizarValor(rs.getBigDecimal("valordebito"));
                        BigDecimal vCred = normalizarValor(rs.getBigDecimal("valorcredito"));
                        somaDebitos = somaDebitos.add(vDeb);
                        somaCreditos = somaCreditos.add(vCred);

                        String valorPartida = sanitizar(rs.getString("valorpartida"));
                        if (valorPartida.isEmpty()) {
                            BigDecimal base = vDeb.compareTo(BigDecimal.ZERO) > 0 ? vDeb : vCred;
                            valorPartida = ULancamentos.formatarValorPartida(base);
                        }

                        linhas.add(montarLinhaLancamento(
                                rs.getLong("clave"),
                                normalizarDataAAAAMMDD(rs.getString("datalancam")),
                                rs.getInt("debitoreduzido"),
                                sanitizar(rs.getString("debitolongo")),
                                rs.getInt("creditoreduzido"),
                                sanitizar(rs.getString("creditolongo")),
                                vDeb,
                                vCred,
                                rs.getInt("codigohistorico"),
                                sanitizar(rs.getString("complemento")),
                                rs.getLong("naoprimeiraformula"),
                                sanitizar(rs.getString("nomecontadebito")),
                                sanitizar(rs.getString("nomecontacredito")),
                                sanitizar(rs.getString("textocodigohistorio")),
                                valorPartida
                        ));
                        quantidade++;
                    }
                }
            }

            if (quantidade == 0) {
                int codVazio = sql.contains("Lancamaux") ? 503 : 300;
                return falha(codVazio, nomeArquivo, msgVazio);
            }

            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(arquivo, StandardCharsets.UTF_8))) {
                for (String linha : linhas) {
                    writer.write(linha);
                    writer.newLine();
                }
            }

            return sucesso(nomeArquivo, arquivo.getAbsolutePath(), quantidade,
                    somaDebitos.setScale(2, RoundingMode.HALF_UP),
                    somaCreditos.setScale(2, RoundingMode.HALF_UP),
                    msgSucesso);
        } catch (IOException | SQLException e) {
            return falha(304, nomeArquivo, "Erro ao exportar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    private static String montarLinhaLancamento(
            long clave,
            String dataAAAAMMDD,
            int debitoReduzido,
            String debitoLongo,
            int creditoReduzido,
            String creditoLongo,
            BigDecimal valorDebito,
            BigDecimal valorCredito,
            int codigoHistorico,
            String complemento,
            long naoPrimeiraFormula,
            String nomeContaDebito,
            String nomeContaCredito,
            String textoCodigoHistorico,
            String valorPartida) {

        return String.join(SEPARADOR,
                String.valueOf(clave),
                sanitizar(dataAAAAMMDD),
                String.valueOf(debitoReduzido),
                sanitizar(debitoLongo),
                String.valueOf(creditoReduzido),
                sanitizar(creditoLongo),
                normalizarValor(valorDebito).toPlainString(),
                normalizarValor(valorCredito).toPlainString(),
                String.valueOf(codigoHistorico),
                sanitizar(complemento),
                String.valueOf(naoPrimeiraFormula),
                sanitizar(nomeContaDebito),
                sanitizar(nomeContaCredito),
                sanitizar(textoCodigoHistorico),
                sanitizar(valorPartida)
        );
    }

    private static int contarRegistros(Connection conn, String tabela) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tabela;
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public static String formatarMoedaBR(BigDecimal valor) {
        DecimalFormatSymbols sym = new DecimalFormatSymbols(new Locale("pt", "BR"));
        sym.setGroupingSeparator('.');
        sym.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,##0.00", sym);
        return df.format(normalizarValor(valor));
    }

    private static BigDecimal normalizarValor(BigDecimal valor) {
        return (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
    }

    private static String normalizarDataAAAAMMDD(String data) {
        if (data == null || data.isBlank()) {
            return "";
        }
        String conv = ValidadorData.paraAAAAMMDD(data);
        return conv != null ? conv : sanitizar(data);
    }

    private static String sanitizar(String s) {
        if (s == null) {
            return "";
        }
        return s.replace('\r', ' ')
                .replace('\n', ' ')
                .replace(';', ',')
                .trim();
    }

    private static ResultadoExportacao sucesso(
            String nomeArquivo,
            String caminhoCompleto,
            int quantidade,
            BigDecimal somaDebitos,
            BigDecimal somaCreditos,
            String mensagem) {
        return new ResultadoExportacao(
                true, 0, nomeArquivo, caminhoCompleto, quantidade,
                normalizarValor(somaDebitos), normalizarValor(somaCreditos), mensagem);
    }

    private static ResultadoExportacao falha(int codigoErro, String nomeArquivo, String mensagem) {
        return new ResultadoExportacao(
                false, codigoErro, nomeArquivo, "", 0, ZERO_MOEDA, ZERO_MOEDA, mensagem);
    }
}
