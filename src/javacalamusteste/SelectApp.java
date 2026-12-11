package javacalamusteste;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

/**
 * Classe centralizada de acesso ao banco de dados H2 embutido (bd/Calamus).
 * Compativel com Java 17 LTS.
 */
public class SelectApp {

    public static final String DB_URL = "jdbc:h2:./bd/Calamus";
    public static final String DB_USER = "sa";
    public static final String DB_PASSWORD = "";

    private static volatile boolean esquemaInicializado = false;

    private static final List<String> DDL_TABELAS = List.of(
        """
        CREATE TABLE IF NOT EXISTS Lancamaux (
            clave INTEGER PRIMARY KEY NOT NULL,
            datalancam VARCHAR(8) NOT NULL,
            debitoreduzido INTEGER NOT NULL,
            debitolongo VARCHAR(20) NOT NULL,
            creditoreduzido INTEGER NOT NULL,
            creditolongo VARCHAR(20) NOT NULL,
            valordebito DECIMAL(15,2) NOT NULL,
            valorcredito DECIMAL(15,2) NOT NULL,
            codigohistorico INTEGER NOT NULL,
            complemento VARCHAR(70),
            naoprimeiraformula INTEGER NOT NULL,
            nomecontadebito VARCHAR(40) NOT NULL,
            nomecontacredito VARCHAR(40) NOT NULL,
            textocodigohistorio VARCHAR(60),
            valorpartida VARCHAR(20)
        )
        """,
        """
        CREATE TABLE IF NOT EXISTS historicos (
            codigohistorico INTEGER PRIMARY KEY NOT NULL,
            textohistorico VARCHAR(40)
        )
        """,
        """
        CREATE TABLE IF NOT EXISTS lancamentos (
            clave INTEGER PRIMARY KEY NOT NULL,
            datalancam VARCHAR(8) NOT NULL,
            debitoreduzido INTEGER NOT NULL,
            debitolongo VARCHAR(20) NOT NULL,
            creditoreduzido INTEGER NOT NULL,
            creditolongo VARCHAR(20) NOT NULL,
            valordebito DECIMAL(15,2) NOT NULL,
            valorcredito DECIMAL(15,2) NOT NULL,
            codigohistorico INTEGER NOT NULL,
            complemento VARCHAR(70),
            naoprimeiraformula INTEGER NOT NULL,
            nomecontadebito VARCHAR(40) NOT NULL,
            nomecontacredito VARCHAR(40) NOT NULL,
            textocodigohistorio VARCHAR(60),
            valorpartida VARCHAR(20)
        )
        """,
        """
        CREATE TABLE IF NOT EXISTS parametrosfixos (
            nomeempresa VARCHAR(40),
            endereco VARCHAR(40),
            cep VARCHAR(10),
            cidade VARCHAR(30),
            Estado VARCHAR(2),
            CGC VARCHAR(20),
            inscricaoestadual VARCHAR(20),
            inscricaomunicipal VARCHAR(20),
            juntacomercial VARCHAR(30)
        )
        """,
        """
        CREATE TABLE IF NOT EXISTS parametrosvariaveis (
            mascara VARCHAR(20) NOT NULL,
            ultimaconta INTEGER,
            ultimohistorico INTEGER,
            ultimaclave INTEGER,
            periodocontabilinicio VARCHAR(8),
            periodocontabilfim VARCHAR(8)
        )
        """,
        """
        CREATE TABLE IF NOT EXISTS planodecontas (
            codigoreduzido INTEGER PRIMARY KEY NOT NULL,
            TIPODECONTA VARCHAR(2) NOT NULL,
            CODIGODECLASSIFICACAO VARCHAR(20),
            NOMEDACONTA VARCHAR(40),
            SALDOINICIACAO INTEGER,
            GRAU INTEGER,
            DATAINIC VARCHAR(8),
            DATAFIN VARCHAR(8),
            SALDINICDEB DECIMAL(15,2),
            SALDINICCRED DECIMAL(15,2),
            MOVDEB DECIMAL(15,2),
            MOVCRED DECIMAL(15,2),
            SALDFINDEB DECIMAL(15,2),
            SALDFINCRED DECIMAL(15,2)
        )
        """
    );

    /**
     * Abre e retorna uma conexao JDBC com o banco H2 embutido ./bd/Calamus.
     * Na primeira conexao da JVM, garante a existencia das 6 tabelas oficiais.
     *
     * @return objeto Connection ativo ou null em caso de falha
     */
    public static Connection connect() {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            if (!esquemaInicializado) {
                synchronized (SelectApp.class) {
                    if (!esquemaInicializado) {
                        inicializarEsquema(conn);
                        esquemaInicializado = true;
                    }
                }
            }
            return conn;
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco H2 (" + DB_URL + "): " + e.getMessage());
            return null;
        }
    }

    /**
     * Garante a criacao das 6 tabelas oficiais do Calamus 2 no banco H2.
     *
     * @param conn conexao ativa com o banco H2
     * @throws SQLException em caso de erro de DDL
     */
    public static void inicializarEsquema(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            for (String ddl : DDL_TABELAS) {
                stmt.execute(ddl);
            }
        }
    }

    /**
     * Retorna a contagem de registros de uma das 6 tabelas oficiais do Calamus 2.
     *
     * @param tabela nome da tabela oficial
     * @return quantidade de registros ou -1 em caso de erro
     */
    public static int contarRegistros(String tabela) {
        String tabelaValidada = switch (tabela.toLowerCase()) {
            case "lancamaux" -> "Lancamaux";
            case "historicos" -> "historicos";
            case "lancamentos" -> "lancamentos";
            case "parametrosfixos" -> "parametrosfixos";
            case "parametrosvariaveis" -> "parametrosvariaveis";
            case "planodecontas" -> "planodecontas";
            default -> throw new IllegalArgumentException("Tabela nao permitida: " + tabela);
        };

        String sql = "SELECT COUNT(*) FROM " + tabelaValidada;
        try (Connection conn = connect();
             PreparedStatement pstmt = conn != null ? conn.prepareStatement(sql) : null) {
            if (pstmt == null) {
                return -1;
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros da tabela " + tabelaValidada + ": " + e.getMessage());
            return -1;
        }
    }
}
