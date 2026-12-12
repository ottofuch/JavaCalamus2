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

/**
 * Regras de negócio, validações de unicidade/integridade e persistência da tabela
 * historicos no banco H2 (Calamus), em Java 17 LTS.
 */
public class UHistoricos {

    public UHistoricos() {
    }

    public UHistoricos(Connection con) {
    }

    // ==================== Regras de Negócio e Validações (Etapa 5) ====================

    /**
     * Calcula automaticamente o próximo código sequencial:
     * MAX(codigohistorico) + 1, ou 1 se a tabela historicos estiver vazia.
     */
    public int calcularProximoCodigoHistorico() {
        return buscarMaiorCodigoDeHistorico() + 1;
    }

    /**
     * Valida os campos de um histórico antes de gravar:
     * - codigohistorico > 0
     * - textohistorico obrigatório, máximo 40 caracteres
     * - unicidade estrita de textohistorico (ignorando caixa e espaços nas pontas)
     *
     * @return lista de mensagens de erro (vazia quando válido)
     */
    public List<String> validarHistorico(int codigoHistorico, String textoHistorico, boolean inclusao) {
        List<String> erros = new ArrayList<>();

        if (codigoHistorico <= 0) {
            erros.add("Código do Histórico deve ser um número inteiro maior que zero.");
        }

        String texto = limpar(textoHistorico);
        if (texto.isEmpty()) {
            erros.add("Texto do Histórico é obrigatório e não pode ficar em branco.");
        } else if (texto.length() > 40) {
            erros.add("Texto do Histórico deve ter no máximo 40 caracteres (atual: " + texto.length() + ").");
        } else if (existeTextoDuplicado(texto, inclusao ? -1 : codigoHistorico)) {
            erros.add("Já existe outro histórico cadastrado com o mesmo texto: '" + texto + "'.");
        }

        return erros;
    }

    /**
     * Verifica se já existe outro registro na tabela historicos com o mesmo textohistorico,
     * ignorando diferenças de maiúsculas/minúsculas e espaços nas pontas.
     */
    public boolean existeTextoDuplicado(String textoHistorico, int ignorarCodigoHistorico) {
        String texto = limpar(textoHistorico);
        if (texto.isEmpty()) {
            return false;
        }
        String sql = (ignorarCodigoHistorico > 0)
                ? "SELECT COUNT(*) FROM historicos WHERE UPPER(TRIM(textohistorico)) = UPPER(?) AND codigohistorico <> ?"
                : "SELECT COUNT(*) FROM historicos WHERE UPPER(TRIM(textohistorico)) = UPPER(?)";

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, texto);
                if (ignorarCodigoHistorico > 0) {
                    ps.setInt(2, ignorarCodigoHistorico);
                }
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar unicidade de textohistorico: " + e.getMessage());
            return true; // por segurança, bloqueia se falhar a validação
        }
    }

    /**
     * Consulta as tabelas lancamentos e Lancamaux verificando se o codigohistorico
     * já foi utilizado em qualquer lançamento contábil.
     */
    public boolean historicoUsadoEmLancamentos(int codigoHistorico) {
        String sqlLanc = "SELECT COUNT(*) FROM lancamentos WHERE codigohistorico = ?";
        String sqlAux  = "SELECT COUNT(*) FROM Lancamaux WHERE codigohistorico = ?";

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return true;
            }
            if (contarPorCodigo(conn, sqlLanc, codigoHistorico) > 0) {
                return true;
            }
            return contarPorCodigo(conn, sqlAux, codigoHistorico) > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao verificar uso do histórico em lançamentos: " + e.getMessage());
            return true;
        }
    }

    private int contarPorCodigo(Connection conn, String sql, int codHist) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codHist);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    /**
     * Verifica se a alteração do histórico está bloqueada por uso em lançamentos.
     *
     * @return mensagem clara para JOptionPane, ou null se a alteração for permitida
     */
    public String verificarBloqueioAlteracao(int codigoHistorico) {
        if (historicoUsadoEmLancamentos(codigoHistorico)) {
            return "O Histórico código " + codigoHistorico
                    + " já está sendo utilizado em lançamentos ('lancamentos' ou 'Lancamaux')\n"
                    + "e não pode ser alterado.";
        }
        return null;
    }

    /**
     * Verifica se a exclusão do histórico está bloqueada por uso em lançamentos.
     *
     * @return mensagem clara para JOptionPane, ou null se a exclusão for permitida
     */
    public String verificarBloqueioExclusao(int codigoHistorico) {
        if (historicoUsadoEmLancamentos(codigoHistorico)) {
            return "O Histórico código " + codigoHistorico
                    + " já está sendo utilizado em lançamentos ('lancamentos' ou 'Lancamaux')\n"
                    + "e não pode ser excluído.";
        }
        return null;
    }

    // ==================== CRUD Principal no H2 ====================

    public int incluirHistorico(int codigoHistorico, String textoHistorico) {
        String sql = "INSERT INTO historicos (codigohistorico, textohistorico) VALUES (?, ?)";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoHistorico);
                ps.setString(2, limpar(textoHistorico));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir histórico no H2: " + e.getMessage());
            return 104;
        }
    }

    public int alterarHistorico(int codigoHistorico, String textoHistorico) {
        String sql = "UPDATE historicos SET textohistorico = ? WHERE codigohistorico = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(textoHistorico));
                ps.setInt(2, codigoHistorico);
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 100;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar histórico no H2: " + e.getMessage());
            return 104;
        }
    }

    public int excluirHistorico(int codigoHistorico) {
        String sql = "DELETE FROM historicos WHERE codigohistorico = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoHistorico);
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 100;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir histórico no H2: " + e.getMessage());
            return 104;
        }
    }

    // ==================== Métodos de Consulta e Compatibilidade ====================

    public int buscarMaiorCodigoDeHistorico() {
        String sql = "SELECT COALESCE(MAX(codigohistorico), 0) FROM historicos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao apurar maior código de histórico: " + e.getMessage());
            return 0;
        }
    }

    public long contarLinhasTabelaHistoricos() {
        return contarLinhasTabelaHistoricos(null);
    }

    public long contarLinhasTabelaHistoricos(Connection con) {
        String sql = "SELECT COUNT(*) FROM historicos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros de historicos: " + e.getMessage());
            return 0;
        }
    }

    public int contagemDeRegistros() {
        return (int) contarLinhasTabelaHistoricos();
    }

    public int verSeTabelaVazia() {
        return contarLinhasTabelaHistoricos() < 1 ? 103 : 0;
    }

    public int verSeTabelaVazia(Connection con) {
        return verSeTabelaVazia();
    }

    public int verificarSeCodHistExiste(Connection con, int intCodHist) {
        return verificarSeCodHistExiste(intCodHist);
    }

    public int verificarSeCodHistExiste(int intCodHist) {
        if (intCodHist <= 0) {
            return 106;
        }
        String sql = "SELECT COUNT(*) FROM historicos WHERE codigohistorico = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 100;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodHist);
                try (ResultSet rs = ps.executeQuery()) {
                    return (rs.next() && rs.getInt(1) > 0) ? 0 : 100;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar código de histórico: " + e.getMessage());
            return 100;
        }
    }

    public int localizarCodigoHistorico(Connection con, int intCodHist) {
        return verificarSeCodHistExiste(intCodHist);
    }

    public String obterTextoDoHistorico(Connection con, int intCodigoHistorico) {
        return obterTextoDoHistorico(intCodigoHistorico);
    }

    public String obterTextoDoHistorico(int intCodigoHistorico) {
        if (intCodigoHistorico <= 0) {
            return "";
        }
        String sql = "SELECT textohistorico FROM historicos WHERE codigohistorico = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoHistorico);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? limpar(rs.getString(1)) : "";
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter texto do histórico: " + e.getMessage());
            return "";
        }
    }

    public String localizarTextoHistorico(int intCodHist) {
        return obterTextoDoHistorico(intCodHist);
    }

    public HistoricosDados consultIdEmUmReg(int idProcurado) {
        return consultIdEmUmReg(idProcurado, 1);
    }

    /**
     * Consulta um registro de histórico no H2:
     * intDirecao: 1 = igual, 2 = anterior (<), 3 = seguinte (>).
     */
    public HistoricosDados consultIdEmUmReg(int idProcurado, int intDirecao) {
        String sql = switch (intDirecao) {
            case 2 -> "SELECT codigohistorico, textohistorico FROM historicos "
                    + "WHERE codigohistorico < ? ORDER BY codigohistorico DESC FETCH FIRST 1 ROW ONLY";
            case 3 -> "SELECT codigohistorico, textohistorico FROM historicos "
                    + "WHERE codigohistorico > ? ORDER BY codigohistorico ASC FETCH FIRST 1 ROW ONLY";
            default -> "SELECT codigohistorico, textohistorico FROM historicos WHERE codigohistorico = ?";
        };
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idProcurado);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new HistoricosDados(rs.getInt(1), limpar(rs.getString(2)));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar histórico por ID: " + e.getMessage());
        }
        return null;
    }

    // ==================== Assinaturas Legadas de CRUD ====================

    public int incluirUmaConta(Connection con, String strCODIGOHISTORICO, String strTEXTOHISTORICO) {
        return incluirUmaConta(strCODIGOHISTORICO, strTEXTOHISTORICO);
    }

    public int incluirUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO) {
        int cod = parseIntSeguro(strCODIGOHISTORICO);
        if (!validarHistorico(cod, strTEXTOHISTORICO, true).isEmpty()) {
            return 104;
        }
        return incluirHistorico(cod, strTEXTOHISTORICO);
    }

    public int alterarUmaConta(Connection con, String strCODIGOHISTORICO, String strTEXTOHISTORICO) {
        return alterarUmaConta(strCODIGOHISTORICO, strTEXTOHISTORICO);
    }

    public int alterarUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO) {
        int cod = parseIntSeguro(strCODIGOHISTORICO);
        if (verificarBloqueioAlteracao(cod) != null) {
            return 104;
        }
        if (!validarHistorico(cod, strTEXTOHISTORICO, false).isEmpty()) {
            return 104;
        }
        return alterarHistorico(cod, strTEXTOHISTORICO);
    }

    public int excluirUmHistorico(Connection con, String strCodigoHistorico) {
        return excluirUmHistorico(strCodigoHistorico);
    }

    public int excluirUmHistorico(String strCodigoHistorico) {
        int cod = parseIntSeguro(strCodigoHistorico);
        if (verificarBloqueioExclusao(cod) != null) {
            return 104;
        }
        return excluirHistorico(cod);
    }

    public int esvaziarTabelaHistoricos(Connection con) {
        String sql = "DELETE FROM historicos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar tabela historicos: " + e.getMessage());
            return 104;
        }
    }

    // ==================== Exportação / Importação (Historic.txt) ====================

    public int exportarHistoricos() {
        return exportarHistoricos(null);
    }

    public int exportarHistoricos(Connection con) {
        if (contarLinhasTabelaHistoricos() < 1) {
            return 103;
        }
        String sql = "SELECT codigohistorico, textohistorico FROM historicos ORDER BY codigohistorico";
        try (Connection conn = SelectApp.connect();
             BufferedWriter writer = new BufferedWriter(
                     new FileWriter("Historic.txt", StandardCharsets.UTF_8))) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    writer.write("\" " + rs.getInt(1) + "^" + limpar(rs.getString(2)) + "\"\n");
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao exportar Historic.txt: " + e.getMessage());
            return 104;
        }
    }

    public int importarHistoricos() {
        return importarHistoricos(null);
    }

    public int importarHistoricos(Connection con) {
        String sql = "INSERT INTO historicos (codigohistorico, textohistorico) VALUES (?, ?)";
        try (BufferedReader reader = new BufferedReader(
                     new FileReader("Historic.txt", StandardCharsets.UTF_8));
             Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 104;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String limpa = linha.replace("\"", "").trim();
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] partes = limpa.split("\\^", -1);
                    if (partes.length < 2) {
                        continue;
                    }
                    int cod = parseIntSeguro(partes[0]);
                    String texto = limpar(partes[1]);
                    if (cod > 0 && !texto.isEmpty()) {
                        ps.setInt(1, cod);
                        ps.setString(2, texto.length() > 40 ? texto.substring(0, 40) : texto);
                        ps.executeUpdate();
                    }
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao importar Historic.txt: " + e.getMessage());
            return 104;
        }
    }

    public String textoDeErro(int intCodErro) {
        return switch (intCodErro) {
            case 100 -> "100. Código de histórico não encontrado.";
            case 103 -> "103. A tabela de Históricos está vazia.";
            case 104 -> "104. Erro ao acessar ou gravar na tabela de Históricos.";
            case 106 -> "106. Código de histórico deve ser um número inteiro maior que zero.";
            default  -> "Código de erro: " + intCodErro;
        };
    }

    private static int parseIntSeguro(String s) {
        try {
            return limpar(s).isEmpty() ? 0 : Integer.parseInt(limpar(s));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
