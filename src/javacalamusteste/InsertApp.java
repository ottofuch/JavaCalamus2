package javacalamusteste;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Classe utilitaria de persistencia no banco de dados H2 (bd/Calamus).
 * Utiliza a conexao centralizada de SelectApp, PreparedStatement e try-with-resources.
 */
public class InsertApp {

    /**
     * Obtem uma conexao com o banco de dados H2 via SelectApp.
     *
     * @return objeto Connection ativo ou null em caso de falha
     */
    public static Connection connect() {
        return SelectApp.connect();
    }

    /**
     * Insere um registro na tabela lancamentos utilizando PreparedStatement.
     * A data (datalancam) deve estar no formato padrao AAAAMMDD (VARCHAR(8)).
     */
    public void insert(
            int clave,
            String datalancam,
            int debitoreduzido,
            String debitolongo,
            int creditoreduzid,
            String creditolongo,
            double valordebito,
            double valorcredito,
            int codigohistorico,
            String complemento,
            int naoprimeiraformula,
            String nomecontadebito,
            String nomecontacredito,
            String textocodigohistorio,
            String valorpartida) {

        String sql = """
                INSERT INTO lancamentos (
                    clave, datalancam, debitoreduzido, debitolongo,
                    creditoreduzido, creditolongo, valordebito, valorcredito,
                    codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn != null ? conn.prepareStatement(sql) : null) {
            if (pstmt == null) {
                System.err.println("Nao foi possivel obter conexao com o banco H2.");
                return;
            }
            pstmt.setInt(1, clave);
            pstmt.setString(2, datalancam);
            pstmt.setInt(3, debitoreduzido);
            pstmt.setString(4, debitolongo);
            pstmt.setInt(5, creditoreduzid);
            pstmt.setString(6, creditolongo);
            pstmt.setBigDecimal(7, BigDecimal.valueOf(valordebito));
            pstmt.setBigDecimal(8, BigDecimal.valueOf(valorcredito));
            pstmt.setInt(9, codigohistorico);
            pstmt.setString(10, complemento);
            pstmt.setInt(11, naoprimeiraformula);
            pstmt.setString(12, nomecontadebito);
            pstmt.setString(13, nomecontacredito);
            pstmt.setString(14, textocodigohistorio);
            pstmt.setString(15, valorpartida);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao inserir lancamento no banco H2: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try (Connection conn = connect()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Conexao com banco H2 estabelecida com sucesso: " + SelectApp.DB_URL);
            } else {
                System.err.println("Falha ao estabelecer conexao com banco H2.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao validar conexao H2: " + e.getMessage());
        }
    }
}
