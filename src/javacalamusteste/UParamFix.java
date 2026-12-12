package javacalamusteste;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Regras de negócio e persistência da tabela parametrosfixos no banco H2 (Calamus).
 * Compativel com Java 17 LTS, usando SelectApp, PreparedStatement e try-with-resources.
 */
public class UParamFix {

    private static final Set<String> UFS_VALIDAS = Set.of(
            "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO",
            "MA", "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI",
            "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
    );

    // CEP obrigatório: xxxxx-xxx (apenas dígitos + hífen)
    private static final String REGEX_CEP = "\\d{5}-\\d{3}";

    // CNPJ numérico tradicional ou alfanumérico vigente desde julho/2026:
    // XX.XXX.XXX/XXXX-XX (12 primeiras posições A-Z ou 0-9, 2 últimas posições numéricas)
    private static final String REGEX_CNPJ =
            "[A-Z0-9]{2}\\.[A-Z0-9]{3}\\.[A-Z0-9]{3}/[A-Z0-9]{4}-\\d{2}";

    // ==================== Validações de Negócio ====================

    /**
     * Valida todos os campos de Parâmetros Fixos segundo as regras do Calamus 2.
     *
     * @return lista de erros encontrados (lista vazia indica dados válidos)
     */
    public static List<String> validarParametrosFixos(
            String nomeEmpresa,
            String endereco,
            String cep,
            String cidade,
            String estado,
            String cgc,
            String inscricaoEstadual,
            String inscricaoMunicipal,
            String juntaComercial) {

        List<String> erros = new ArrayList<>();

        String emp = limpar(nomeEmpresa);
        String end = limpar(endereco);
        String cepLimpo = limpar(cep);
        String cid = limpar(cidade);
        String uf = limpar(estado);
        String cnpj = limpar(cgc);
        String ie = limpar(inscricaoEstadual);
        String im = limpar(inscricaoMunicipal);
        String jc = limpar(juntaComercial);

        if (emp.isEmpty()) {
            erros.add("Empresa é obrigatória.");
        } else if (emp.length() > 40) {
            erros.add("Empresa deve ter no máximo 40 caracteres.");
        }

        if (end.isEmpty()) {
            erros.add("Endereço é obrigatório.");
        } else if (end.length() > 40) {
            erros.add("Endereço deve ter no máximo 40 caracteres.");
        }

        if (cepLimpo.isEmpty()) {
            erros.add("CEP é obrigatório.");
        } else if (!cepLimpo.matches(REGEX_CEP)) {
            erros.add("CEP inválido. Utilize o formato xxxxx-xxx (apenas dígitos e hífen).");
        }

        if (cid.isEmpty()) {
            erros.add("Cidade é obrigatória.");
        } else if (cid.length() > 30) {
            erros.add("Cidade deve ter no máximo 30 caracteres.");
        }

        if (uf.isEmpty()) {
            erros.add("Estado (UF) é obrigatório.");
        } else if (!uf.matches("[A-Z]{2}") || !UFS_VALIDAS.contains(uf)) {
            erros.add("Estado inválido. Informe uma UF brasileira válida com 2 letras maiúsculas (ex.: RJ, SP).");
        }

        if (cnpj.isEmpty()) {
            erros.add("CNPJ (CGC) é obrigatório.");
        } else if (!cnpj.matches(REGEX_CNPJ)) {
            erros.add("CNPJ inválido. Utilize o formato XX.XXX.XXX/XXXX-XX "
                    + "(12 posições alfanuméricas A-Z/0-9 e 2 dígitos verificadores numéricos).");
        }

        // Campos opcionais e de preenchimento livre (respeitando limites do banco H2)
        if (ie.length() > 20) {
            erros.add("Inscrição Estadual deve ter no máximo 20 caracteres.");
        }
        if (im.length() > 20) {
            erros.add("Inscrição Municipal deve ter no máximo 20 caracteres.");
        }
        if (jc.length() > 30) {
            erros.add("Junta Comercial deve ter no máximo 30 caracteres.");
        }

        return erros;
    }

    // ==================== Consultas e Persistência no H2 ====================

    public long contarLinhasTabelaParamFix() {
        return contarLinhasTabelaParamFix(null);
    }

    public long contarLinhasTabelaParamFix(Connection con) {
        String sql = "SELECT COUNT(*) FROM parametrosfixos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros em parametrosfixos: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Busca o registro único de parametrosfixos no banco H2.
     *
     * @return {@link ParamFixosData} encontrado ou null se a tabela estiver vazia
     */
    public ParamFixosData buscarParametrosFixos() {
        String sql = """
                SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                       inscricaoestadual, inscricaomunicipal, juntacomercial
                FROM parametrosfixos
                FETCH FIRST 1 ROW ONLY
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ParamFixosData(
                            limpar(rs.getString("nomeempresa")),
                            limpar(rs.getString("endereco")),
                            limpar(rs.getString("cep")),
                            limpar(rs.getString("cidade")),
                            limpar(rs.getString("Estado")),
                            limpar(rs.getString("CGC")),
                            limpar(rs.getString("inscricaoestadual")),
                            limpar(rs.getString("inscricaomunicipal")),
                            limpar(rs.getString("juntacomercial"))
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar parametrosfixos: " + e.getMessage());
        }
        return null;
    }

    /**
     * Inclui o registro inicial na tabela parametrosfixos (somente quando a tabela estiver vazia).
     *
     * @return 0 se gravado com sucesso, ou código de erro > 0 em caso de falha
     */
    public int incluirParametrosFixos(
            String nomeEmpresa,
            String endereco,
            String cep,
            String cidade,
            String estado,
            String cgc,
            String inscricaoEstadual,
            String inscricaoMunicipal,
            String juntaComercial) {

        if (contarLinhasTabelaParamFix() >= 1) {
            return 62;
        }

        String sql = """
                INSERT INTO parametrosfixos (
                    nomeempresa, endereco, cep, cidade, Estado, CGC,
                    inscricaoestadual, inscricaomunicipal, juntacomercial
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 61;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(nomeEmpresa));
                ps.setString(2, limpar(endereco));
                ps.setString(3, limpar(cep));
                ps.setString(4, limpar(cidade));
                ps.setString(5, limpar(estado).toUpperCase());
                ps.setString(6, limpar(cgc).toUpperCase());
                ps.setString(7, limpar(inscricaoEstadual));
                ps.setString(8, limpar(inscricaoMunicipal));
                ps.setString(9, limpar(juntaComercial));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir parametrosfixos: " + e.getMessage());
            return 61;
        }
    }

    /**
     * Mantém assinatura legada utilizada por outros módulos, delegando para o INSERT seguro no H2.
     */
    public int incluirRegistroLancamentos(
            Connection con,
            String strNomeEmpresa,
            String strEndereco,
            String strCep,
            String strCidade,
            String strEstado,
            String strCNPJ,
            String strInscricaoEstadual,
            String strInscricaoMunicipal,
            String strJuntaComercial) {
        return incluirParametrosFixos(
                strNomeEmpresa,
                strEndereco,
                strCep,
                strCidade,
                strEstado,
                strCNPJ,
                strInscricaoEstadual,
                strInscricaoMunicipal,
                strJuntaComercial
        );
    }

    /**
     * Atualiza o registro de parametrosfixos preservando o CGC imutável após a primeira gravação.
     *
     * @return 0 se atualizado com sucesso, ou código de erro > 0 em caso de falha
     */
    public int alterarRegistroEmParamFix(
            Connection con,
            String strNomeEmpresa,
            String strEndereco,
            String strCep,
            String strCidade,
            String strEstado,
            String strCNPJ,
            String strInscricaoEstadual,
            String strInscricaoMunicipal,
            String strJuntaComercial) {

        if (contarLinhasTabelaParamFix() < 1) {
            return 60;
        }

        // CGC é imutável após a primeira gravação — intencionalmente fora do UPDATE
        String sql = """
                UPDATE parametrosfixos SET
                    nomeempresa = ?,
                    endereco = ?,
                    cep = ?,
                    cidade = ?,
                    Estado = ?,
                    inscricaoestadual = ?,
                    inscricaomunicipal = ?,
                    juntacomercial = ?
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 61;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(strNomeEmpresa));
                ps.setString(2, limpar(strEndereco));
                ps.setString(3, limpar(strCep));
                ps.setString(4, limpar(strCidade));
                ps.setString(5, limpar(strEstado).toUpperCase());
                ps.setString(6, limpar(strInscricaoEstadual));
                ps.setString(7, limpar(strInscricaoMunicipal));
                ps.setString(8, limpar(strJuntaComercial));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar parametrosfixos: " + e.getMessage());
            return 61;
        }
    }

    public int esvaziarTabelaParametrosFixos(Connection con) {
        String sql = "DELETE FROM parametrosfixos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 61;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar parametrosfixos: " + e.getMessage());
            return 61;
        }
    }

    public String obterNomeDaEmpresa() {
        return obterNomeDaEmpresa(null);
    }

    public String obterNomeDaEmpresa(Connection con) {
        ParamFixosData dados = buscarParametrosFixos();
        if (dados == null) {
            return "-60";
        }
        return dados.getNOMEEMPRESA();
    }

    /**
     * Retorna os 9 campos da empresa separados por '|' (usado em Termos de Abertura e Encerramento).
     */
    public String obterConteudoCamposDaEmpresa(Connection con) {
        ParamFixosData d = buscarParametrosFixos();
        if (d == null) {
            return "";
        }
        return String.join("|",
                d.getNOMEEMPRESA(),
                d.getENDERECO(),
                d.getCEP(),
                d.getCIDADE(),
                d.getESTADO(),
                d.getCGC(),
                d.getINSCRICAOESTADUAL(),
                d.getINSCRICAOMUNICIPAL(),
                d.getJUNTACOMERCIAL()
        );
    }

    /**
     * Exporta parametrosfixos para o arquivo ParamFix.txt no formato legado delimitado por '^'.
     */
    public int exportarParametrosFixos(Connection con) {
        ParamFixosData d = buscarParametrosFixos();
        if (d == null) {
            return 60;
        }
        String linha = "\" "
                + d.getNOMEEMPRESA()        + "^"
                + d.getENDERECO()           + "^"
                + d.getCEP()                + "^"
                + d.getCIDADE()             + "^"
                + d.getESTADO()             + "^"
                + d.getCGC()                + "^"
                + d.getINSCRICAOESTADUAL()  + "^"
                + d.getINSCRICAOMUNICIPAL() + "^"
                + d.getJUNTACOMERCIAL()
                + "\"\n";

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("ParamFix.txt", StandardCharsets.UTF_8))) {
            writer.write(linha);
            return 0;
        } catch (IOException e) {
            System.err.println("Erro ao gravar arquivo ParamFix.txt: " + e.getMessage());
            return 61;
        }
    }

    /**
     * Importa parametrosfixos a partir do arquivo ParamFix.txt delimitado por '^' para o H2.
     */
    public int importarParametrosFixos(Connection con) {
        String sql = """
                INSERT INTO parametrosfixos (
                    nomeempresa, endereco, cep, cidade, Estado, CGC,
                    inscricaoestadual, inscricaomunicipal, juntacomercial
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (BufferedReader reader = new BufferedReader(
                     new FileReader("ParamFix.txt", StandardCharsets.UTF_8));
             Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 61;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String limpa = linha.replace("\"", "").trim();
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] partes = limpa.split("\\^", -1);
                    ps.setString(1, obterParte(partes, 0));
                    ps.setString(2, obterParte(partes, 1));
                    ps.setString(3, obterParte(partes, 2));
                    ps.setString(4, obterParte(partes, 3));
                    ps.setString(5, obterParte(partes, 4).toUpperCase());
                    ps.setString(6, obterParte(partes, 5).toUpperCase());
                    ps.setString(7, obterParte(partes, 6));
                    ps.setString(8, obterParte(partes, 7));
                    ps.setString(9, obterParte(partes, 8));
                    ps.executeUpdate();
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao importar ParamFix.txt: " + e.getMessage());
            return 61;
        }
    }

    private static String obterParte(String[] partes, int indice) {
        return indice < partes.length ? limpar(partes[indice]) : "";
    }

    private static String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
