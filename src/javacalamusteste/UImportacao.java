package javacalamusteste;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Serviço centralizado de importação e validação de dados do Calamus 2 (Etapa 9).
 *
 * Regras oficiais:
 * - Separador padrão ';' (com fallback automático para '^' legado).
 * - Datas sempre tratadas como String (AAAAMMDD) via ValidadorData.
 * - Valores monetários tratados com BigDecimal (escala fixa de 2 casas decimais).
 * - Persistência transacional no banco H2 via SelectApp.connect(), PreparedStatement e try-with-resources.
 */
public class UImportacao {

    public static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    public static final String ARQ_ERROS_IMPORTACAO = "ErrosImp.txt";

    /**
     * Modos oficiais de transferência de LancamAux para lancamentos.
     */
    public enum ModoImportacaoLancamentos {
        EXERCICIO_MANTER_CLAVES("Exercício inteiro — Manter claves do arquivo"),
        EXERCICIO_NOVAS_CLAVES("Exercício inteiro — Gerar novas claves a partir de 1"),
        ARQUIVO_EXTERNO("Arquivo externo — Gerar novas claves a partir de MAX(clave) + 1");

        private final String descricao;

        ModoImportacaoLancamentos(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    /**
     * Resultado padronizado de operações de importação e transferência.
     */
    public record ResultadoImportacao(
            boolean sucesso,
            int codigoErro,
            String caminhoArquivo,
            int quantidadeRegistros,
            BigDecimal somaDebitos,
            BigDecimal somaCreditos,
            String mensagem,
            List<String> detalhesErros) {

        public BigDecimal diferenca() {
            BigDecimal d = somaDebitos == null ? ZERO_MOEDA : somaDebitos;
            BigDecimal c = somaCreditos == null ? ZERO_MOEDA : somaCreditos;
            return d.subtract(c).setScale(2, RoundingMode.HALF_UP);
        }
    }

    /**
     * Resultado detalhado da validação da tabela temporária LancamAux.
     */
    public record ResultadoValidacao(
            boolean aprovado,
            int quantidadeRegistros,
            BigDecimal somaDebitos,
            BigDecimal somaCreditos,
            BigDecimal diferenca,
            String resumo,
            List<String> erros) {
    }

    // ==================== 1. Importar Parâmetros Fixos ====================

    public ResultadoImportacao importarParametrosFixos() {
        return importarParametrosFixos(new File(UExportacao.ARQ_PARAM_FIXOS));
    }

    public ResultadoImportacao importarParametrosFixos(File arquivo) {
        if (arquivo == null || !arquivo.isFile()) {
            String nome = arquivo == null ? UExportacao.ARQ_PARAM_FIXOS : arquivo.getPath();
            return falha(61, nome, "Arquivo de Parâmetros Fixos não encontrado: " + nome, List.of());
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(61, arquivo.getAbsolutePath(), "Não foi possível conectar ao banco H2.", List.of());
            }
            if (contarRegistros(conn, "parametrosfixos") > 0) {
                return falha(62, arquivo.getAbsolutePath(),
                        "A tabela Parâmetros Fixos não está vazia. A importação só é permitida com a tabela vazia.",
                        List.of());
            }

            List<ParamFixosData> registros = new ArrayList<>();
            List<String> erros = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(arquivo, StandardCharsets.UTF_8))) {
                String linhaBruta;
                int numLinha = 0;
                while ((linhaBruta = reader.readLine()) != null) {
                    numLinha++;
                    String limpa = limparLinhaBruta(linhaBruta, numLinha == 1);
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = quebrarCampos(limpa);
                    if (numLinha == 1 && p.length >= 2
                            && "nomeempresa".equalsIgnoreCase(limpar(p[0]))
                            && "endereco".equalsIgnoreCase(limpar(p[1]))) {
                        continue;
                    }
                    if (p.length < 6) {
                        erros.add("Linha " + numLinha + ": quantidade insuficiente de colunas (esperado até 9, encontrado " + p.length + ").");
                        continue;
                    }
                    String emp = parte(p, 0);
                    String end = parte(p, 1);
                    String cep = parte(p, 2);
                    String cid = parte(p, 3);
                    String uf  = parte(p, 4).toUpperCase();
                    String cgc = parte(p, 5).toUpperCase();
                    String ie  = parte(p, 6);
                    String im  = parte(p, 7);
                    String jc  = parte(p, 8);

                    List<String> errosLinha = UParamFix.validarParametrosFixos(emp, end, cep, cid, uf, cgc, ie, im, jc);
                    for (String e : errosLinha) {
                        erros.add("Linha " + numLinha + ": " + e);
                    }
                    registros.add(new ParamFixosData(emp, end, cep, cid, uf, cgc, ie, im, jc));
                }
            }

            if (registros.isEmpty() && erros.isEmpty()) {
                return falha(60, arquivo.getAbsolutePath(),
                        "O arquivo selecionado não contém registros de Parâmetros Fixos.", List.of());
            }
            if (registros.size() > 1) {
                erros.add("A tabela Parâmetros Fixos aceita apenas 1 registro (encontrados " + registros.size() + ").");
            }
            if (!erros.isEmpty()) {
                return falha(61, arquivo.getAbsolutePath(),
                        "Importação de Parâmetros Fixos bloqueada devido a inconsistências nos dados.", erros);
            }

            String sql = """
                    INSERT INTO parametrosfixos (
                        nomeempresa, endereco, cep, cidade, Estado, CGC,
                        inscricaoestadual, inscricaomunicipal, juntacomercial
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int totalInseridos = 0;
                for (ParamFixosData d : registros) {
                    ps.setString(1, d.getNOMEEMPRESA());
                    ps.setString(2, d.getENDERECO());
                    ps.setString(3, d.getCEP());
                    ps.setString(4, d.getCIDADE());
                    ps.setString(5, d.getESTADO());
                    ps.setString(6, d.getCGC());
                    ps.setString(7, d.getINSCRICAOESTADUAL());
                    ps.setString(8, d.getINSCRICAOMUNICIPAL());
                    ps.setString(9, d.getJUNTACOMERCIAL());
                    totalInseridos += ps.executeUpdate();
                }
                if (totalInseridos != registros.size()) {
                    throw new SQLException("INSERT em parametrosfixos afetou " + totalInseridos
                            + " linha(s), esperado " + registros.size() + ".");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            return sucesso(arquivo.getAbsolutePath(), registros.size(), ZERO_MOEDA, ZERO_MOEDA,
                    "Parâmetros Fixos importados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(61, arquivo.getAbsolutePath(),
                    "Erro ao importar Parâmetros Fixos: " + e.getMessage(), List.of());
        }
    }

    // ==================== 2. Importar Parâmetros Variáveis ====================

    public ResultadoImportacao importarParametrosVariaveis() {
        return importarParametrosVariaveis(new File(UExportacao.ARQ_PARAM_VAR));
    }

    public ResultadoImportacao importarParametrosVariaveis(File arquivo) {
        if (arquivo == null || !arquivo.isFile()) {
            String nome = arquivo == null ? UExportacao.ARQ_PARAM_VAR : arquivo.getPath();
            return falha(704, nome, "Arquivo de Parâmetros Variáveis não encontrado: " + nome, List.of());
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(704, arquivo.getAbsolutePath(), "Não foi possível conectar ao banco H2.", List.of());
            }
            if (contarRegistros(conn, "parametrosvariaveis") > 0) {
                return falha(705, arquivo.getAbsolutePath(),
                        "A tabela Parâmetros Variáveis não está vazia. A importação só é permitida com a tabela vazia.",
                        List.of());
            }

            List<ParamVarData> registros = new ArrayList<>();
            List<String> erros = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(arquivo, StandardCharsets.UTF_8))) {
                String linhaBruta;
                int numLinha = 0;
                while ((linhaBruta = reader.readLine()) != null) {
                    numLinha++;
                    String limpa = limparLinhaBruta(linhaBruta, numLinha == 1);
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = quebrarCampos(limpa);
                    if (numLinha == 1 && p.length >= 1 && "mascara".equalsIgnoreCase(limpar(p[0]))) {
                        continue;
                    }
                    if (p.length < 6) {
                        erros.add("Linha " + numLinha + ": quantidade insuficiente de colunas (esperado 6, encontrado " + p.length + ").");
                        continue;
                    }

                    String mascara = parte(p, 0);
                    int ultimaConta = parseIntSeguro(parte(p, 1));
                    int ultimoHist = parseIntSeguro(parte(p, 2));
                    int ultimaClave = parseIntSeguro(parte(p, 3));
                    String inicioRaw = parte(p, 4);
                    String fimRaw = parte(p, 5);

                    List<String> errosLinha = UParamVar.validarParametrosVariaveis(mascara, true, inicioRaw, fimRaw);
                    for (String e : errosLinha) {
                        erros.add("Linha " + numLinha + ": " + e);
                    }
                    String inicio = ValidadorData.paraAAAAMMDD(inicioRaw);
                    String fim = ValidadorData.paraAAAAMMDD(fimRaw);
                    registros.add(new ParamVarData(
                            mascara, ultimaConta, ultimoHist, ultimaClave,
                            inicio == null ? "" : inicio,
                            fim == null ? "" : fim));
                }
            }

            if (registros.isEmpty() && erros.isEmpty()) {
                return falha(700, arquivo.getAbsolutePath(),
                        "O arquivo selecionado não contém registros de Parâmetros Variáveis.", List.of());
            }
            if (registros.size() > 1) {
                erros.add("A tabela Parâmetros Variáveis aceita apenas 1 registro (encontrados " + registros.size() + ").");
            }
            if (!erros.isEmpty()) {
                return falha(706, arquivo.getAbsolutePath(),
                        "Importação de Parâmetros Variáveis bloqueada devido a inconsistências nos dados.", erros);
            }

            String sql = """
                    INSERT INTO parametrosvariaveis (
                        mascara, ultimaconta, ultimohistorico, ultimaclave,
                        periodocontabilinicio, periodocontabilfim
                    ) VALUES (?, ?, ?, ?, ?, ?)
                    """;
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int totalInseridos = 0;
                for (ParamVarData d : registros) {
                    ps.setString(1, d.getMascara());
                    ps.setInt(2, d.getULTIMACONTA());
                    ps.setInt(3, d.getULTIMOHISTORICO());
                    ps.setInt(4, d.getULTIMACLAVE());
                    ps.setString(5, d.getPERIODOCONTABILINICIO());
                    ps.setString(6, d.getPERIODOCONTABILFIM());
                    totalInseridos += ps.executeUpdate();
                }
                if (totalInseridos != registros.size()) {
                    throw new SQLException("INSERT em parametrosvariaveis afetou " + totalInseridos
                            + " linha(s), esperado " + registros.size() + ".");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            return sucesso(arquivo.getAbsolutePath(), registros.size(), ZERO_MOEDA, ZERO_MOEDA,
                    "Parâmetros Variáveis importados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(704, arquivo.getAbsolutePath(),
                    "Erro ao importar Parâmetros Variáveis: " + e.getMessage(), List.of());
        }
    }

    // ==================== 3. Importar Plano de Contas ====================

    public ResultadoImportacao importarPlanoDeContas() {
        return importarPlanoDeContas(new File(UExportacao.ARQ_PLANO_NORMAL));
    }

    /**
     * Importa o Plano de Contas com validação estrita da máscara configurada em parametrosvariaveis.
     *
     * Regras:
     * - planodecontas deve estar vazia.
     * - parametrosfixos e parametrosvariaveis devem já estar preenchidas (pré-condição).
     * - Todos os registros são validados contra a máscara antes da gravação; se qualquer registro
     *   divergir, nenhum registro é gravado (bloqueio/rollback total) e todos os detalhes são retornados.
     */
    public ResultadoImportacao importarPlanoDeContas(File arquivo) {
        if (arquivo == null || !arquivo.isFile()) {
            String nome = arquivo == null ? UExportacao.ARQ_PLANO_NORMAL : arquivo.getPath();
            return falha(204, nome, "Arquivo de Plano de Contas não encontrado: " + nome, List.of());
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(204, arquivo.getAbsolutePath(), "Não foi possível conectar ao banco H2.", List.of());
            }
            if (contarRegistros(conn, "planodecontas") > 0) {
                return falha(204, arquivo.getAbsolutePath(),
                        "A tabela Plano de Contas não está vazia. A importação só é permitida com a tabela vazia.",
                        List.of());
            }

            // Pré-condição: parâmetros fixos e variáveis já devem estar importados
            if (contarRegistros(conn, "parametrosfixos") < 1) {
                return falha(60, arquivo.getAbsolutePath(),
                        "Pré-condição não atendida: importe primeiro os Parâmetros Fixos antes do Plano de Contas.",
                        List.of());
            }
            if (contarRegistros(conn, "parametrosvariaveis") < 1) {
                return falha(700, arquivo.getAbsolutePath(),
                        "Pré-condição não atendida: importe primeiro os Parâmetros Variáveis antes do Plano de Contas.",
                        List.of());
            }

            UParamVar uParamVar = new UParamVar();
            String mascara = uParamVar.obterMascara();
            String erroMascara = UParamVar.validarMascara(mascara);
            if (erroMascara != null) {
                return falha(704, arquivo.getAbsolutePath(),
                        "Máscara inválida em Parâmetros Variáveis: " + erroMascara, List.of());
            }

            List<LinhaPlanoContas> registros = new ArrayList<>();
            List<String> erros = new ArrayList<>();
            Set<Integer> codigosReduzidosVistos = new HashSet<>();
            Set<String> classificacoesVistas = new HashSet<>();

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(arquivo, StandardCharsets.UTF_8))) {
                String linhaBruta;
                int numLinha = 0;
                while ((linhaBruta = reader.readLine()) != null) {
                    numLinha++;
                    String limpa = limparLinhaBruta(linhaBruta, numLinha == 1);
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = quebrarCampos(limpa);
                    if (numLinha == 1 && p.length >= 1 && "codigoreduzido".equalsIgnoreCase(limpar(p[0]))) {
                        continue;
                    }
                    if (p.length < 6) {
                        erros.add("Linha " + numLinha + ": menos de 6 colunas (encontrado " + p.length + ").");
                        continue;
                    }

                    int codRed = parseIntSeguro(parte(p, 0));
                    String tipo = PlanoContasDados.normalizarTipoConta(parte(p, 1));
                    String codClassif = parte(p, 2);
                    String nomeConta = parte(p, 3);
                    int saldoIniciacao = parseIntSeguro(parte(p, 4));

                    if (codRed <= 0) {
                        erros.add("Linha " + numLinha + ": Código Reduzido inválido ('" + parte(p, 0) + "').");
                    } else if (!codigosReduzidosVistos.add(codRed)) {
                        erros.add("Linha " + numLinha + ": Código Reduzido duplicado no arquivo (" + codRed + ").");
                    }

                    if (!("R".equals(tipo) || "S".equals(tipo) || "A".equals(tipo))) {
                        erros.add("Linha " + numLinha + " (Cód. " + codRed + "): Tipo de Conta inválido ('"
                                + parte(p, 1) + "'). Use R, S ou A.");
                    }

                    if (nomeConta.isEmpty()) {
                        erros.add("Linha " + numLinha + " (Cód. " + codRed + "): Nome da Conta está em branco.");
                    } else if (nomeConta.length() > 40) {
                        erros.add("Linha " + numLinha + " (Cód. " + codRed + "): Nome da Conta excede 40 caracteres.");
                    }

                    // Validação estrita contra a máscara vigente (método centralizado em UPlanoContas)
                    String tipoParaValidacao = ("R".equals(tipo) || "S".equals(tipo) || "A".equals(tipo))
                            ? tipo : null;
                    if (!UPlanoContas.validarCodigoComMascara(codClassif, mascara, tipoParaValidacao)) {
                        List<String> errosMascaraLinha = UPlanoContas.obterErrosCodigoComMascara(
                                codClassif, mascara, tipoParaValidacao);
                        for (String em : errosMascaraLinha) {
                            erros.add("Linha " + numLinha + " (Cód. " + codRed + " / '" + codClassif + "'): " + em);
                        }
                    }

                    if (!codClassif.isEmpty() && !classificacoesVistas.add(codClassif)) {
                        erros.add("Linha " + numLinha + ": Código de Classificação duplicado no arquivo ('"
                                + codClassif + "').");
                    }

                    int grau = codClassif.isEmpty() ? 0 : codClassif.split("\\.", -1).length;

                    String dataInic = "";
                    String dataFin = "";
                    if (p.length > 6 && !parte(p, 6).isEmpty()) {
                        String conv = ValidadorData.paraAAAAMMDD(parte(p, 6));
                        if (conv == null) {
                            erros.add("Linha " + numLinha + " (Cód. " + codRed + "): DATAINIC inválida ('" + parte(p, 6) + "').");
                        } else {
                            dataInic = conv;
                        }
                    }
                    if (p.length > 7 && !parte(p, 7).isEmpty()) {
                        String conv = ValidadorData.paraAAAAMMDD(parte(p, 7));
                        if (conv == null) {
                            erros.add("Linha " + numLinha + " (Cód. " + codRed + "): DATAFIN inválida ('" + parte(p, 7) + "').");
                        } else {
                            dataFin = conv;
                        }
                    }

                    BigDecimal saldInicDeb  = p.length > 8  ? parseBigDecimalSeguro(parte(p, 8))  : ZERO_MOEDA;
                    BigDecimal saldInicCred = p.length > 9  ? parseBigDecimalSeguro(parte(p, 9))  : ZERO_MOEDA;
                    BigDecimal movDeb       = p.length > 10 ? parseBigDecimalSeguro(parte(p, 10)) : ZERO_MOEDA;
                    BigDecimal movCred      = p.length > 11 ? parseBigDecimalSeguro(parte(p, 11)) : ZERO_MOEDA;
                    BigDecimal saldFinDeb   = p.length > 12 ? parseBigDecimalSeguro(parte(p, 12)) : ZERO_MOEDA;
                    BigDecimal saldFinCred  = p.length > 13 ? parseBigDecimalSeguro(parte(p, 13)) : ZERO_MOEDA;

                    registros.add(new LinhaPlanoContas(
                            codRed, tipo, codClassif, nomeConta, saldoIniciacao, grau,
                            dataInic, dataFin,
                            saldInicDeb, saldInicCred, movDeb, movCred, saldFinDeb, saldFinCred));
                }
            }

            if (registros.isEmpty() && erros.isEmpty()) {
                return falha(206, arquivo.getAbsolutePath(),
                        "O arquivo selecionado não contém contas para importar.", List.of());
            }

            // Bloqueio total (nenhum registro é gravado se houver qualquer erro de máscara ou estrutura)
            if (!erros.isEmpty()) {
                return falha(204, arquivo.getAbsolutePath(),
                        "Importação do Plano de Contas CANCELADA (nenhum registro foi gravado). "
                                + "Foram encontradas " + erros.size()
                                + " divergência(s) em relação à máscara '" + mascara + "' ou estrutura.",
                        erros);
            }

            String sql = """
                    INSERT INTO planodecontas (
                        codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                        SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                        SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int totalInseridos = 0;
                for (LinhaPlanoContas r : registros) {
                    ps.setInt(1, r.codRed);
                    ps.setString(2, r.tipo);
                    ps.setString(3, r.codClassif);
                    ps.setString(4, r.nomeConta);
                    ps.setInt(5, r.saldoIniciacao);
                    ps.setInt(6, r.grau);
                    ps.setString(7, r.dataInic);
                    ps.setString(8, r.dataFin);
                    ps.setBigDecimal(9, r.saldInicDeb);
                    ps.setBigDecimal(10, r.saldInicCred);
                    ps.setBigDecimal(11, r.movDeb);
                    ps.setBigDecimal(12, r.movCred);
                    ps.setBigDecimal(13, r.saldFinDeb);
                    ps.setBigDecimal(14, r.saldFinCred);
                    totalInseridos += ps.executeUpdate();
                }
                if (totalInseridos != registros.size()) {
                    throw new SQLException("INSERT em planodecontas afetou " + totalInseridos
                            + " linha(s), esperado " + registros.size() + ".");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            return sucesso(arquivo.getAbsolutePath(), registros.size(), ZERO_MOEDA, ZERO_MOEDA,
                    "Plano de Contas importado com sucesso (máscara '" + mascara + "' validada integralmente).");
        } catch (IOException | SQLException e) {
            return falha(204, arquivo.getAbsolutePath(),
                    "Erro ao importar Plano de Contas (rollback executado): " + e.getMessage(), List.of());
        }
    }

    /**
     * Valida estritamente um código de classificação contábil contra a máscara configurada,
     * delegando para o método centralizado em {@link UPlanoContas}.
     */
    public static List<String> validarCodigoContraMascaraEstrita(
            String codClassif, String tipoNormalizado, String mascara, String[] gruposMascara) {
        return UPlanoContas.obterErrosCodigoComMascara(codClassif, mascara, tipoNormalizado);
    }

    // ==================== 4. Importar Históricos ====================

    public ResultadoImportacao importarHistoricos() {
        return importarHistoricos(new File(UExportacao.ARQ_HISTORICOS));
    }

    /**
     * Importa a tabela historicos apenas se ela estiver vazia.
     */
    public ResultadoImportacao importarHistoricos(File arquivo) {
        if (arquivo == null || !arquivo.isFile()) {
            String nome = arquivo == null ? UExportacao.ARQ_HISTORICOS : arquivo.getPath();
            return falha(104, nome, "Arquivo de Históricos não encontrado: " + nome, List.of());
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(104, arquivo.getAbsolutePath(), "Não foi possível conectar ao banco H2.", List.of());
            }
            if (contarRegistros(conn, "historicos") > 0) {
                return falha(104, arquivo.getAbsolutePath(),
                        "A tabela de Históricos não está vazia. A importação só é permitida com a tabela vazia.",
                        List.of());
            }

            List<HistoricosDados> registros = new ArrayList<>();
            List<String> erros = new ArrayList<>();
            Set<Integer> codigosVistos = new HashSet<>();

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(arquivo, StandardCharsets.UTF_8))) {
                String linhaBruta;
                int numLinha = 0;
                while ((linhaBruta = reader.readLine()) != null) {
                    numLinha++;
                    String limpa = limparLinhaBruta(linhaBruta, numLinha == 1);
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = quebrarCampos(limpa);
                    if (numLinha == 1 && p.length >= 1 && "codigohistorico".equalsIgnoreCase(limpar(p[0]))) {
                        continue;
                    }
                    if (p.length < 2) {
                        erros.add("Linha " + numLinha + ": menos de 2 colunas (esperado codigohistorico;textohistorico).");
                        continue;
                    }
                    int cod = parseIntSeguro(parte(p, 0));
                    String texto = parte(p, 1);

                    if (cod <= 0) {
                        erros.add("Linha " + numLinha + ": Código de histórico inválido ('" + parte(p, 0) + "').");
                    } else if (!codigosVistos.add(cod)) {
                        erros.add("Linha " + numLinha + ": Código de histórico duplicado no arquivo (" + cod + ").");
                    }
                    if (texto.isEmpty()) {
                        erros.add("Linha " + numLinha + " (Cód. " + cod + "): Texto do histórico está em branco.");
                    } else if (texto.length() > 40) {
                        texto = texto.substring(0, 40);
                    }

                    registros.add(new HistoricosDados(cod, texto));
                }
            }

            if (registros.isEmpty() && erros.isEmpty()) {
                return falha(103, arquivo.getAbsolutePath(),
                        "O arquivo selecionado não contém históricos para importar.", List.of());
            }
            if (!erros.isEmpty()) {
                return falha(104, arquivo.getAbsolutePath(),
                        "Importação de Históricos bloqueada devido a inconsistências nos dados.", erros);
            }

            String sql = "INSERT INTO historicos (codigohistorico, textohistorico) VALUES (?, ?)";
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int totalInseridos = 0;
                for (HistoricosDados h : registros) {
                    ps.setInt(1, h.getCodigohistorico());
                    ps.setString(2, h.getTextohistorico());
                    totalInseridos += ps.executeUpdate();
                }
                if (totalInseridos != registros.size()) {
                    throw new SQLException("INSERT em historicos afetou " + totalInseridos
                            + " linha(s), esperado " + registros.size() + ".");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            return sucesso(arquivo.getAbsolutePath(), registros.size(), ZERO_MOEDA, ZERO_MOEDA,
                    "Históricos importados com sucesso.");
        } catch (IOException | SQLException e) {
            return falha(104, arquivo.getAbsolutePath(),
                    "Erro ao importar Históricos: " + e.getMessage(), List.of());
        }
    }

    // ==================== 5. Importar Lançamentos (Estágio 0: Esvaziar LancamAux) ====================

    public ResultadoImportacao esvaziarLancamAux() {
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(304, "", "Não foi possível conectar ao banco H2.", List.of());
            }
            int removidos;
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Lancamaux")) {
                removidos = ps.executeUpdate();
            }
            if (!conn.getAutoCommit()) {
                conn.commit();
            }
            if (removidos > 0) {
                SelectApp.sincronizarDisco(conn);
            }
            return sucesso("", removidos, ZERO_MOEDA, ZERO_MOEDA,
                    removidos == 0
                            ? "A tabela auxiliar LancamAux já estava vazia."
                            : "Tabela auxiliar LancamAux esvaziada (" + removidos + " registro(s) removido(s)).");
        } catch (SQLException e) {
            return falha(304, "", "Erro ao esvaziar LancamAux: " + e.getMessage(), List.of());
        }
    }

    // ==================== 5. Importar Lançamentos (Estágio 1: Arquivo -> LancamAux) ====================

    /**
     * Carrega um arquivo .csv ou .txt (separador ';' ou '^' legado) exclusivamente para
     * a tabela temporária LancamAux — nunca diretamente para lancamentos.
     */
    public ResultadoImportacao importarArquivoParaLancamAux(File arquivo) {
        if (arquivo == null || !arquivo.isFile()) {
            String nome = arquivo == null ? UExportacao.ARQ_LANCAMENTOS : arquivo.getPath();
            return falha(304, nome, "Arquivo de lançamentos não encontrado: " + nome, List.of());
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return falha(304, arquivo.getAbsolutePath(), "Não foi possível conectar ao banco H2.", List.of());
            }
            if (contarRegistros(conn, "Lancamaux") > 0) {
                return falha(517, arquivo.getAbsolutePath(),
                        "A tabela auxiliar LancamAux não está vazia. Clique em 'Esvaziar Arquivo Auxiliar' antes de importar.",
                        List.of());
            }

            List<LancamentosDados> registros = new ArrayList<>();
            List<String> errosLeitura = new ArrayList<>();
            Set<Long> clavesNoArquivo = new HashSet<>();
            long seqClaveAuto = 1L;
            BigDecimal somaDeb = ZERO_MOEDA;
            BigDecimal somaCred = ZERO_MOEDA;

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(arquivo, StandardCharsets.UTF_8))) {
                String linhaBruta;
                int numLinha = 0;
                while ((linhaBruta = reader.readLine()) != null) {
                    numLinha++;
                    String limpa = limparLinhaBruta(linhaBruta, numLinha == 1);
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = quebrarCampos(limpa);
                    if (numLinha == 1 && p.length >= 2 && "clave".equalsIgnoreCase(limpar(p[0]))) {
                        continue;
                    }
                    if (p.length < 10) {
                        errosLeitura.add("Linha " + numLinha + ": estrutura inválida (esperado 15 colunas, encontrado " + p.length + ").");
                        continue;
                    }

                    long claveLida = parseLongSeguro(parte(p, 0));
                    long claveEfetiva = claveLida;
                    if (claveEfetiva <= 0L || !clavesNoArquivo.add(claveEfetiva)) {
                        while (!clavesNoArquivo.add(seqClaveAuto)) {
                            seqClaveAuto++;
                        }
                        claveEfetiva = seqClaveAuto++;
                    }

                    String dataRaw = parte(p, 1);
                    String dataBanco = ValidadorData.paraAAAAMMDD(dataRaw);
                    if (dataBanco == null) {
                        // Preserva até 8 chars para que o estágio Validar Dados reporte claramente
                        dataBanco = truncar(dataRaw, 8);
                    }

                    int debRed = parseIntSeguro(parte(p, 2));
                    String debLongo = truncar(parte(p, 3), 20);
                    int credRed = parseIntSeguro(parte(p, 4));
                    String credLongo = truncar(parte(p, 5), 20);

                    BigDecimal valDeb = parseBigDecimalSeguro(parte(p, 6));
                    BigDecimal valCred = parseBigDecimalSeguro(parte(p, 7));
                    int codHist = parseIntSeguro(parte(p, 8));
                    String complemento = truncar(parte(p, 9), 70);
                    long npf = p.length > 10 ? parseLongSeguro(parte(p, 10)) : 0L;
                    String nomeDeb = p.length > 11 ? truncar(parte(p, 11), 40) : "";
                    String nomeCred = p.length > 12 ? truncar(parte(p, 12), 40) : "";
                    String textoHist = p.length > 13 ? truncar(parte(p, 13), 60) : "";
                    String valorPartida = p.length > 14 ? truncar(parte(p, 14), 20) : "";
                    if (valorPartida.isEmpty()) {
                        BigDecimal base = valDeb.compareTo(BigDecimal.ZERO) > 0 ? valDeb : valCred;
                        valorPartida = ULancamentos.formatarValorPartida(base);
                    }

                    somaDeb = somaDeb.add(valDeb);
                    somaCred = somaCred.add(valCred);

                    registros.add(new LancamentosDados(
                            claveEfetiva, dataBanco, debRed, debLongo, credRed, credLongo,
                            valDeb, valCred, codHist, complemento, npf,
                            nomeDeb, nomeCred, textoHist, valorPartida));
                }
            }

            if (!errosLeitura.isEmpty()) {
                return falha(304, arquivo.getAbsolutePath(),
                        "Erros estruturais ao ler o arquivo. Nenhum registro foi carregado em LancamAux.",
                        errosLeitura);
            }
            if (registros.isEmpty()) {
                return falha(300, arquivo.getAbsolutePath(),
                        "O arquivo selecionado não contém registros de lançamentos.", List.of());
            }

            String sqlInsert = """
                    INSERT INTO Lancamaux (
                        clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                        valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                        nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                int totalInseridos = 0;
                for (LancamentosDados d : registros) {
                    preencherStatementLancamento(ps, d);
                    int afetados = ps.executeUpdate();
                    if (afetados != 1) {
                        throw new SQLException("INSERT em Lancamaux afetou " + afetados
                                + " linha(s) para clave " + d.getClave() + " (esperado 1).");
                    }
                    totalInseridos += afetados;
                }
                if (totalInseridos != registros.size()) {
                    throw new SQLException("INSERT em Lancamaux afetou " + totalInseridos
                            + " linha(s), esperado " + registros.size() + ".");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            return sucesso(arquivo.getAbsolutePath(), registros.size(),
                    somaDeb.setScale(2, RoundingMode.HALF_UP),
                    somaCred.setScale(2, RoundingMode.HALF_UP),
                    "Arquivo carregado em LancamAux com sucesso. Execute 'Validar Dados Importados' antes de transferir.");
        } catch (IOException | SQLException e) {
            return falha(304, arquivo.getAbsolutePath(),
                    "Erro ao carregar arquivo para LancamAux: " + e.getMessage(), List.of());
        }
    }

    // ==================== 5. Importar Lançamentos (Estágio 2: Validar LancamAux) ====================

    /**
     * Valida integralmente todos os registros presentes em LancamAux:
     * - Soma total de débitos == soma total de créditos (BigDecimal, diferença 0,00) + equilíbrio por lote múltiplo.
     * - Para cada conta informada (débito e/ou crédito): existência de codigoreduzido, correspondência exata
     *   com CODIGODECLASSIFICACAO e NOMEDACONTA em planodecontas, e obrigatoriedade de TIPODECONTA = 'A'.
     * - Existência do código e correspondência do texto em historicos.
     * - Data válida e dentro de [periodocontabilinicio, periodocontabilfim] em parametrosvariaveis.
     */
    public ResultadoValidacao validarLancamAux() {
        List<String> erros = new ArrayList<>();
        BigDecimal somaDebitos = ZERO_MOEDA;
        BigDecimal somaCreditos = ZERO_MOEDA;
        int totalRegistros = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                erros.add("Não foi possível conectar ao banco H2.");
                return new ResultadoValidacao(false, 0, ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA,
                        "Erro de conexão com o banco H2.", erros);
            }

            // Pré-condições das tabelas de referência
            UParamVar uParamVar = new UParamVar();
            ParamVarData paramVar = uParamVar.buscarParametrosVariaveis();
            if (paramVar == null) {
                erros.add("A tabela Parâmetros Variáveis está vazia (período contábil não configurado).");
            }
            String periodoIni = paramVar == null ? "" : limpar(paramVar.getPERIODOCONTABILINICIO());
            String periodoFim = paramVar == null ? "" : limpar(paramVar.getPERIODOCONTABILFIM());
            if (paramVar != null && !ValidadorData.isPeriodoValido(periodoIni, periodoFim)) {
                erros.add("O período contábil configurado em Parâmetros Variáveis é inválido ("
                        + periodoIni + " a " + periodoFim + ").");
            }

            Map<Integer, PlanoContasDados> mapaContas = carregarMapaPlanoContas(conn);
            if (mapaContas.isEmpty()) {
                erros.add("A tabela Plano de Contas está vazia.");
            }

            Map<Integer, String> mapaHistoricos = carregarMapaHistoricos(conn);
            if (mapaHistoricos.isEmpty()) {
                erros.add("A tabela de Históricos está vazia.");
            }

            List<LancamentosDados> linhasAux = carregarLancamAux(conn);
            totalRegistros = linhasAux.size();
            if (linhasAux.isEmpty()) {
                erros.add("A tabela auxiliar LancamAux está vazia.");
                return new ResultadoValidacao(false, 0, ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA,
                        "Nenhum registro encontrado em LancamAux para validar.", erros);
            }

            Map<Long, BigDecimal> somaDebLote = new LinkedHashMap<>();
            Map<Long, BigDecimal> somaCredLote = new LinkedHashMap<>();

            for (LancamentosDados d : linhasAux) {
                String prefixo = "Clave " + d.getClave() + ": ";
                BigDecimal vDeb = normalizarValor(d.getValordebito());
                BigDecimal vCred = normalizarValor(d.getValorcredito());
                somaDebitos = somaDebitos.add(vDeb);
                somaCreditos = somaCreditos.add(vCred);

                // 1. Data dentro do período contábil
                String dataBanco = ValidadorData.paraAAAAMMDD(d.getDatalancam());
                if (dataBanco == null) {
                    erros.add(prefixo + "Data inválida ('" + d.getDatalancam() + "').");
                } else if (!periodoIni.isEmpty() && !periodoFim.isEmpty()
                        && !ValidadorData.isDataDentroDoPeriodo(dataBanco, periodoIni, periodoFim)) {
                    erros.add(prefixo + "Data (" + ValidadorData.formatarParaExibicao(dataBanco)
                            + ") fora do período contábil ("
                            + ValidadorData.formatarParaExibicao(periodoIni) + " a "
                            + ValidadorData.formatarParaExibicao(periodoFim) + ").");
                }

                // 2. Valores não negativos e coerentes
                if (vDeb.compareTo(BigDecimal.ZERO) < 0 || vCred.compareTo(BigDecimal.ZERO) < 0) {
                    erros.add(prefixo + "Valores de débito/crédito não podem ser negativos.");
                }
                if (vDeb.compareTo(BigDecimal.ZERO) == 0 && vCred.compareTo(BigDecimal.ZERO) == 0) {
                    erros.add(prefixo + "Valor de débito e valor de crédito estão ambos zerados.");
                }

                // 3. Regras de partida simples vs múltipla
                int debRed = d.getDebitoreduzido();
                int credRed = d.getCreditoreduzido();
                long npf = d.getNaoprimeiraformula();

                if (npf < 0L) {
                    erros.add(prefixo + "Registro marcado com CNPF negativo (" + npf + " — exclusão lógica pendente).");
                } else if (npf == 0L) {
                    // Partida simples (1ª fórmula)
                    if (debRed <= 0 || credRed <= 0) {
                        erros.add(prefixo + "Lançamento simples (CNPF=0) exige conta de Débito e conta de Crédito > 0.");
                    } else if (debRed == credRed) {
                        erros.add(prefixo + "Conta de Débito e conta de Crédito não podem ser iguais (" + debRed + ").");
                    }
                    if (vDeb.compareTo(vCred) != 0) {
                        erros.add(prefixo + "Em lançamento simples, valor de débito ("
                                + UExportacao.formatarMoedaBR(vDeb) + ") difere do valor de crédito ("
                                + UExportacao.formatarMoedaBR(vCred) + ").");
                    }
                } else {
                    // Partida múltipla (CNPF > 0)
                    if (debRed <= 0 && credRed <= 0) {
                        erros.add(prefixo + "Lançamento múltiplo (CNPF " + npf + ") sem conta de Débito nem de Crédito.");
                    }
                    if (debRed > 0 && vDeb.compareTo(BigDecimal.ZERO) <= 0) {
                        erros.add(prefixo + "Conta de Débito informada (" + debRed + "), mas valordebito <= 0.");
                    }
                    if (credRed > 0 && vCred.compareTo(BigDecimal.ZERO) <= 0) {
                        erros.add(prefixo + "Conta de Crédito informada (" + credRed + "), mas valorcredito <= 0.");
                    }
                    if (debRed == 0 && vDeb.compareTo(BigDecimal.ZERO) > 0) {
                        erros.add(prefixo + "valordebito > 0 sem conta de Débito informada.");
                    }
                    if (credRed == 0 && vCred.compareTo(BigDecimal.ZERO) > 0) {
                        erros.add(prefixo + "valorcredito > 0 sem conta de Crédito informada.");
                    }
                    somaDebLote.merge(npf, vDeb, BigDecimal::add);
                    somaCredLote.merge(npf, vCred, BigDecimal::add);
                }

                // 4. Validação da Conta de Débito (código reduzido 0 indica lado não utilizado em partida múltipla)
                if (debRed != 0) {
                    validarContaNoPlano(
                            erros, prefixo, "Débito", debRed, d.getDebitolongo(), d.getNomecontadebito(), mapaContas);
                }

                // 5. Validação da Conta de Crédito (código reduzido 0 indica lado não utilizado em partida múltipla)
                if (credRed != 0) {
                    validarContaNoPlano(
                            erros, prefixo, "Crédito", credRed, d.getCreditolongo(), d.getNomecontacredito(), mapaContas);
                }

                // 6. Validação do Histórico (código 0 indica ausência de histórico padronizado; valida apenas codHist != 0)
                int codHist = d.getCodigohistorico();
                if (codHist < 0) {
                    erros.add(prefixo + "Código do Histórico inválido (" + codHist + ").");
                } else if (codHist > 0) {
                    String textoHistLanc = limpar(d.getTextocodigohistorio());
                    String textoHistBanco = mapaHistoricos.get(codHist);
                    if (textoHistBanco == null) {
                        erros.add(prefixo + "Código do Histórico " + codHist + " não existe na tabela historicos.");
                    } else if (textoHistLanc.isEmpty()) {
                        erros.add(prefixo + "Texto do Histórico está em branco para o código " + codHist
                                + " (esperado '" + textoHistBanco + "').");
                    } else if (!textoHistBanco.equalsIgnoreCase(textoHistLanc)) {
                        erros.add(prefixo + "Texto do Histórico ('" + textoHistLanc
                                + "') não confere com a tabela historicos ('" + textoHistBanco
                                + "') para o código " + codHist + ".");
                    }
                }
            }

            // 7. Igualdade exata global: Soma Débitos == Soma Créditos (BigDecimal)
            BigDecimal diferenca = somaDebitos.subtract(somaCreditos).setScale(2, RoundingMode.HALF_UP);
            if (diferenca.compareTo(BigDecimal.ZERO) != 0) {
                erros.add(0, "Soma dos Débitos (R$ " + UExportacao.formatarMoedaBR(somaDebitos)
                        + ") difere da Soma dos Créditos (R$ " + UExportacao.formatarMoedaBR(somaCreditos)
                        + ") — Diferença: R$ " + UExportacao.formatarMoedaBR(diferenca) + ".");
            }

            // 8. Equilíbrio de cada lote múltiplo (CNPF > 0)
            for (Map.Entry<Long, BigDecimal> entry : somaDebLote.entrySet()) {
                long cnpf = entry.getKey();
                BigDecimal dLote = normalizarValor(entry.getValue());
                BigDecimal cLote = normalizarValor(somaCredLote.get(cnpf));
                if (dLote.compareTo(cLote) != 0) {
                    erros.add("Lançamento Múltiplo CNPF " + cnpf + " desequilibrado: Débitos R$ "
                            + UExportacao.formatarMoedaBR(dLote) + " != Créditos R$ "
                            + UExportacao.formatarMoedaBR(cLote) + ".");
                }
            }

            if (!erros.isEmpty()) {
                gravarLogErros(erros);
                return new ResultadoValidacao(
                        false, totalRegistros,
                        somaDebitos.setScale(2, RoundingMode.HALF_UP),
                        somaCreditos.setScale(2, RoundingMode.HALF_UP),
                        diferenca,
                        "Validação REPROVADA: " + erros.size()
                                + " erro(s) encontrado(s). Detalhes salvos em " + ARQ_ERROS_IMPORTACAO + ".",
                        erros);
            }

            return new ResultadoValidacao(
                    true, totalRegistros,
                    somaDebitos.setScale(2, RoundingMode.HALF_UP),
                    somaCreditos.setScale(2, RoundingMode.HALF_UP),
                    ZERO_MOEDA,
                    "Validação APROVADA! Todos os " + totalRegistros
                            + " registro(s) estão consistentes e prontos para transferência.",
                    Collections.emptyList());
        } catch (SQLException e) {
            erros.add("Erro SQL durante validação: " + e.getMessage());
            return new ResultadoValidacao(false, totalRegistros, somaDebitos, somaCreditos,
                    somaDebitos.subtract(somaCreditos), "Erro ao validar LancamAux.", erros);
        }
    }

    private static void validarContaNoPlano(
            List<String> erros,
            String prefixo,
            String lado,
            int codRed,
            String codLongoLanc,
            String nomeContaLanc,
            Map<Integer, PlanoContasDados> mapaContas) {

        PlanoContasDados conta = mapaContas.get(codRed);
        if (conta == null) {
            erros.add(prefixo + "Conta de " + lado + " (código reduzido " + codRed
                    + ") não existe no Plano de Contas.");
            return;
        }
        String tipo = PlanoContasDados.normalizarTipoConta(conta.getTIPODECONTA());
        if (!"A".equalsIgnoreCase(tipo)) {
            erros.add(prefixo + "Conta de " + lado + " " + codRed + " (" + conta.getNOMEDACONTA()
                    + ") é do tipo '" + tipo + "'. Somente contas Analíticas ('A') são permitidas.");
        }
        String codLongoBanco = limpar(conta.getCODIGODECLASSIFICACAO());
        String codLongoInformado = limpar(codLongoLanc);
        if (!codLongoBanco.equals(codLongoInformado)) {
            erros.add(prefixo + "Código contábil de " + lado + " ('" + codLongoInformado
                    + "') não confere com o Plano de Contas ('" + codLongoBanco
                    + "') para o código reduzido " + codRed + ".");
        }
        String nomeBanco = limpar(conta.getNOMEDACONTA());
        String nomeInformado = limpar(nomeContaLanc);
        if (nomeInformado.isEmpty() || !nomeBanco.equalsIgnoreCase(nomeInformado)) {
            erros.add(prefixo + "Nome da conta de " + lado + " ('" + nomeInformado
                    + "') não confere com o Plano de Contas ('" + nomeBanco
                    + "') para o código reduzido " + codRed + ".");
        }
    }

    // ==================== 5. Importar Lançamentos (Estágio 3: Transferir LancamAux -> lancamentos) ====================

    /**
     * Copia os registros de LancamAux para lancamentos somente se TODOS os registros passarem
     * na validação completa. Executa a cópia em transação única (tudo ou nada).
     */
    public ResultadoImportacao transferirLancamAuxParaLancamentos(ModoImportacaoLancamentos modo) {
        if (modo == null) {
            return falha(304, "", "Modo de importação não informado.", List.of());
        }

        // Revalidação obrigatória antes de transferir
        ResultadoValidacao validacao = validarLancamAux();
        if (!validacao.aprovado()) {
            return falha(304, "",
                    "Transferência BLOQUEADA: os dados em LancamAux não foram aprovados na validação.",
                    validacao.erros());
        }

        int qtdLancamentosAntes = 0;
        int totalInseridos = 0;
        long primeiraClave = 0L;
        long ultimaClave = 0L;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                String msg = "Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL
                        + " -> " + SelectApp.obterCaminhoBancoResolvido() + ").";
                System.err.println(msg);
                return falha(304, "", msg, List.of());
            }

            qtdLancamentosAntes = contarRegistros(conn, "lancamentos");
            if ((modo == ModoImportacaoLancamentos.EXERCICIO_MANTER_CLAVES
                    || modo == ModoImportacaoLancamentos.EXERCICIO_NOVAS_CLAVES)
                    && qtdLancamentosAntes > 0) {
                return falha(304, "",
                        "No modo '" + modo.getDescricao() + "', a tabela lancamentos deve estar vazia "
                                + "(atualmente possui " + qtdLancamentosAntes + " registro(s)). "
                                + "Para adicionar lançamentos externos, selecione o modo 'Arquivo externo'.",
                        List.of());
            }

            List<LancamentosDados> linhasAux = carregarLancamAux(conn);
            if (linhasAux.isEmpty()) {
                return falha(503, "", "A tabela auxiliar LancamAux está vazia.", List.of());
            }

            boolean manterClaves = (modo == ModoImportacaoLancamentos.EXERCICIO_MANTER_CLAVES);
            long proximaClave = 1L;
            if (modo == ModoImportacaoLancamentos.ARQUIVO_EXTERNO) {
                proximaClave = obterClaveMaximaLancamentos(conn) + 1L;
            }

            // Mapeamento de claves e CNPF (naoprimeiraformula) para lotes múltiplos
            Map<Long, Long> mapaNovoCnpf = new HashMap<>();
            List<LancamentosDados> prontos = new ArrayList<>(linhasAux.size());
            Set<Long> clavesFinais = new HashSet<>();

            for (LancamentosDados orig : linhasAux) {
                long claveDestino = manterClaves ? orig.getClave() : proximaClave++;
                if (claveDestino <= 0L || !clavesFinais.add(claveDestino)) {
                    return falha(304, "",
                            "Transferência bloqueada: clave inválida ou repetida (" + claveDestino + ").",
                            List.of());
                }

                long npfDestino = orig.getNaoprimeiraformula();
                if (!manterClaves && npfDestino > 0L) {
                    npfDestino = mapaNovoCnpf.computeIfAbsent(orig.getNaoprimeiraformula(), k -> claveDestino);
                }

                String dataBanco = ValidadorData.paraAAAAMMDD(orig.getDatalancam());
                prontos.add(new LancamentosDados(
                        claveDestino,
                        dataBanco == null ? limpar(orig.getDatalancam()) : dataBanco,
                        orig.getDebitoreduzido(),
                        orig.getDebitolongo(),
                        orig.getCreditoreduzido(),
                        orig.getCreditolongo(),
                        normalizarValor(orig.getValordebito()),
                        normalizarValor(orig.getValorcredito()),
                        orig.getCodigohistorico(),
                        orig.getComplemento(),
                        npfDestino,
                        orig.getNomecontadebito(),
                        orig.getNomecontacredito(),
                        orig.getTextocodigohistorio(),
                        orig.getValorpartida()));
            }

            String sqlInsert = """
                    INSERT INTO lancamentos (
                        clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                        valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                        nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;

            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                for (LancamentosDados d : prontos) {
                    preencherStatementLancamento(ps, d);
                    int afetados = ps.executeUpdate();
                    if (afetados != 1) {
                        throw new SQLException("INSERT em lancamentos afetou " + afetados
                                + " linha(s) para clave " + d.getClave() + " (esperado 1).");
                    }
                    totalInseridos += afetados;
                }
                if (totalInseridos == 0 || totalInseridos != prontos.size()) {
                    throw new SQLException("Transferência inconsistente: inseridos " + totalInseridos
                            + " de " + prontos.size() + " registro(s) esperado(s) em lancamentos.");
                }
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                SelectApp.sincronizarDisco(conn);
            } catch (SQLException | RuntimeException ex) {
                executarRollbackSeguro(conn, ex);
                throw ex;
            } finally {
                restaurarAutoCommitSeguro(conn, autoCommitAnterior);
            }

            primeiraClave = prontos.get(0).getClave();
            ultimaClave = prontos.get(prontos.size() - 1).getClave();
        } catch (SQLException e) {
            String erroDetalhado = "Erro SQL ao transferir LancamAux -> lancamentos no banco H2 ("
                    + SelectApp.obterCaminhoBancoResolvido() + "): " + e.getMessage()
                    + " [SQLState=" + e.getSQLState() + ", ErrorCode=" + e.getErrorCode() + "]";
            System.err.println(erroDetalhado);
            return falha(304, "",
                    "Erro ao transferir dados para lancamentos (rollback executado):\n" + erroDetalhado,
                    List.of());
        }

        // Verificação pós-commit em uma nova conexão H2 para confirmar persistência efetiva em disco
        int qtdEsperadaApos = qtdLancamentosAntes + totalInseridos;
        int qtdConfirmadaApos = SelectApp.contarRegistros("lancamentos");
        if (qtdConfirmadaApos < qtdEsperadaApos || totalInseridos == 0) {
            String msg = "Falha na confirmação de persistência em lancamentos após commit no H2 ("
                    + SelectApp.obterCaminhoBancoResolvido() + "): antes=" + qtdLancamentosAntes
                    + ", inseridos=" + totalInseridos + ", esperado=" + qtdEsperadaApos
                    + ", confirmado=" + qtdConfirmadaApos + ".";
            System.err.println(msg);
            return falha(304, "", msg, List.of());
        }

        return sucesso("", totalInseridos, validacao.somaDebitos(), validacao.somaCreditos(),
                "Transferência concluída com sucesso! " + totalInseridos
                        + " lançamento(s) copiado(s) e confirmado(s) na tabela lancamentos (claves "
                        + primeiraClave + " a " + ultimaClave + "; total atual: "
                        + qtdConfirmadaApos + ").");
    }

    private static void executarRollbackSeguro(Connection conn, Throwable erroOriginal) {
        if (conn == null) {
            return;
        }
        try {
            if (!conn.isClosed() && !conn.getAutoCommit()) {
                conn.rollback();
            }
        } catch (SQLException rollbackEx) {
            erroOriginal.addSuppressed(rollbackEx);
            System.err.println("Erro secundário ao executar rollback no H2: " + rollbackEx.getMessage());
        }
    }

    private static void restaurarAutoCommitSeguro(Connection conn, boolean autoCommitAnterior) {
        if (conn == null) {
            return;
        }
        try {
            if (!conn.isClosed() && conn.getAutoCommit() != autoCommitAnterior) {
                conn.setAutoCommit(autoCommitAnterior);
            }
        } catch (SQLException ex) {
            System.err.println("Aviso: falha ao restaurar autoCommit no H2: " + ex.getMessage());
        }
    }

    // ==================== Auxiliares de Banco e Parsing ====================

    private static Map<Integer, PlanoContasDados> carregarMapaPlanoContas(Connection conn) throws SQLException {
        Map<Integer, PlanoContasDados> mapa = new HashMap<>();
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int codRed = rs.getInt("codigoreduzido");
                PlanoContasDados d = new PlanoContasDados(
                        codRed,
                        PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA")),
                        limpar(rs.getString("CODIGODECLASSIFICACAO")),
                        limpar(rs.getString("NOMEDACONTA")),
                        rs.getInt("SALDOINICIACAO"),
                        rs.getInt("GRAU"),
                        limpar(rs.getString("DATAINIC")),
                        limpar(rs.getString("DATAFIN")),
                        rs.getDouble("SALDINICDEB"),
                        rs.getDouble("SALDINICCRED"),
                        rs.getDouble("MOVDEB"),
                        rs.getDouble("MOVCRED"),
                        rs.getDouble("SALDFINDEB"),
                        rs.getDouble("SALDFINCRED"));
                mapa.put(codRed, d);
            }
        }
        return mapa;
    }

    private static Map<Integer, String> carregarMapaHistoricos(Connection conn) throws SQLException {
        Map<Integer, String> mapa = new HashMap<>();
        String sql = "SELECT codigohistorico, textohistorico FROM historicos";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                mapa.put(rs.getInt("codigohistorico"), limpar(rs.getString("textohistorico")));
            }
        }
        return mapa;
    }

    private static List<LancamentosDados> carregarLancamAux(Connection conn) throws SQLException {
        List<LancamentosDados> lista = new ArrayList<>();
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM Lancamaux
                ORDER BY clave
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new LancamentosDados(
                        rs.getLong("clave"),
                        limpar(rs.getString("datalancam")),
                        rs.getInt("debitoreduzido"),
                        limpar(rs.getString("debitolongo")),
                        rs.getInt("creditoreduzido"),
                        limpar(rs.getString("creditolongo")),
                        normalizarValor(rs.getBigDecimal("valordebito")),
                        normalizarValor(rs.getBigDecimal("valorcredito")),
                        rs.getInt("codigohistorico"),
                        limpar(rs.getString("complemento")),
                        rs.getLong("naoprimeiraformula"),
                        limpar(rs.getString("nomecontadebito")),
                        limpar(rs.getString("nomecontacredito")),
                        limpar(rs.getString("textocodigohistorio")),
                        limpar(rs.getString("valorpartida"))));
            }
        }
        return lista;
    }

    private static void preencherStatementLancamento(PreparedStatement ps, LancamentosDados d) throws SQLException {
        ps.setLong(1, d.getClave());
        ps.setString(2, truncar(d.getDatalancam(), 8));
        ps.setInt(3, d.getDebitoreduzido());
        ps.setString(4, truncar(d.getDebitolongo(), 20));
        ps.setInt(5, d.getCreditoreduzido());
        ps.setString(6, truncar(d.getCreditolongo(), 20));
        ps.setBigDecimal(7, normalizarValor(d.getValordebito()));
        ps.setBigDecimal(8, normalizarValor(d.getValorcredito()));
        ps.setInt(9, d.getCodigohistorico());
        ps.setString(10, truncar(d.getComplemento(), 70));
        ps.setLong(11, d.getNaoprimeiraformula());
        ps.setString(12, truncar(d.getNomecontadebito(), 40));
        ps.setString(13, truncar(d.getNomecontacredito(), 40));
        ps.setString(14, truncar(d.getTextocodigohistorio(), 60));
        ps.setString(15, truncar(d.getValorpartida(), 20));
    }

    private static int contarRegistros(Connection conn, String tabela) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tabela;
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private static long obterClaveMaximaLancamentos(Connection conn) throws SQLException {
        String sql = "SELECT COALESCE(MAX(clave), 0) FROM lancamentos";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getLong(1) : 0L;
        }
    }

    private static void gravarLogErros(List<String> erros) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(ARQ_ERROS_IMPORTACAO, StandardCharsets.UTF_8))) {
            for (String erro : erros) {
                writer.write(erro);
                writer.newLine();
            }
        } catch (IOException ignored) {
            // Erros também são exibidos diretamente na tela
        }
    }

    private static String limparLinhaBruta(String linha, boolean primeiraLinha) {
        if (linha == null) {
            return "";
        }
        String s = linha;
        if (primeiraLinha && !s.isEmpty() && s.charAt(0) == '\uFEFF') {
            s = s.substring(1);
        }
        s = s.trim();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
            s = s.substring(1, s.length() - 1).trim();
        }
        return s;
    }

    private static String[] quebrarCampos(String linha) {
        String sep = linha.contains(";") ? ";" : (linha.contains("^") ? "\\^" : ";");
        return linha.split(sep, -1);
    }

    private static String parte(String[] arr, int idx) {
        return idx < arr.length ? limpar(arr[idx]) : "";
    }

    private static int parseIntSeguro(String s) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? 0 : Integer.parseInt(t);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static long parseLongSeguro(String s) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? 0L : Long.parseLong(t);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /**
     * Interpreta valores numéricos com ponto ou vírgula decimal (ex.: 1234.56, 1234,56 ou 1.234,56).
     */
    public static BigDecimal parseBigDecimalSeguro(String s) {
        String t = limpar(s);
        if (t.isEmpty()) {
            return ZERO_MOEDA;
        }
        if (t.contains(",") && t.contains(".")) {
            if (t.lastIndexOf(',') > t.lastIndexOf('.')) {
                t = t.replace(".", "").replace(',', '.');
            } else {
                t = t.replace(",", "");
            }
        } else if (t.contains(",")) {
            t = t.replace(',', '.');
        }
        try {
            return new BigDecimal(t).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            return ZERO_MOEDA;
        }
    }

    private static BigDecimal normalizarValor(BigDecimal v) {
        return (v == null ? BigDecimal.ZERO : v).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    private static String truncar(String s, int max) {
        String limpo = limpar(s);
        return limpo.length() > max ? limpo.substring(0, max) : limpo;
    }

    private static ResultadoImportacao sucesso(
            String caminho, int qtd, BigDecimal somaDeb, BigDecimal somaCred, String msg) {
        return new ResultadoImportacao(
                true, 0, caminho, qtd,
                normalizarValor(somaDeb), normalizarValor(somaCred),
                msg, Collections.emptyList());
    }

    private static ResultadoImportacao falha(
            int codigoErro, String caminho, String msg, List<String> detalhes) {
        return new ResultadoImportacao(
                false, codigoErro, caminho, 0, ZERO_MOEDA, ZERO_MOEDA,
                msg, detalhes == null ? Collections.emptyList() : detalhes);
    }

    private record LinhaPlanoContas(
            int codRed,
            String tipo,
            String codClassif,
            String nomeConta,
            int saldoIniciacao,
            int grau,
            String dataInic,
            String dataFin,
            BigDecimal saldInicDeb,
            BigDecimal saldInicCred,
            BigDecimal movDeb,
            BigDecimal movCred,
            BigDecimal saldFinDeb,
            BigDecimal saldFinCred) {
    }
}
