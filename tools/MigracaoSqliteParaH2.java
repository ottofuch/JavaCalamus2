import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Utilitario temporario de migracao em Java 17:
 * Le os dados do banco SQLite (./bd/calamus.s3db), converte todas as datas
 * para VARCHAR(8) no formato AAAAMMDD e importa tabela por tabela para o
 * novo banco H2 embutido (./bd/Calamus).
 *
 * Uso:
 *   javac tools/MigracaoSqliteParaH2.java
 *   java -cp "tools;lib/h2-2.3.232.jar;subsidios/sqlite-jdbc.jar" MigracaoSqliteParaH2
 */
public class MigracaoSqliteParaH2 {

    private static final String SQLITE_URL = "jdbc:sqlite:./bd/calamus.s3db";
    private static final String H2_URL = "jdbc:h2:./bd/Calamus";
    private static final String H2_USER = "sa";
    private static final String H2_PASSWORD = "";

    private static final DateTimeFormatter FORMATO_DESTINO =
            DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);

    private static final List<DateTimeFormatter> FORMATOS_ORIGEM = List.of(
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT),
            DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT),
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT),
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT),
            DateTimeFormatter.ofPattern("ddMMuuuu").withResolverStyle(ResolverStyle.STRICT)
    );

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

    public static void main(String[] args) throws Exception {
        String sqliteUrl = args.length > 0 ? "jdbc:sqlite:" + args[0] : SQLITE_URL;
        String h2Url = args.length > 1 ? "jdbc:h2:" + args[1] : H2_URL;

        System.out.println("=== Migracao SQLite -> H2 (Calamus 2 / Java 17) ===");
        System.out.println("Origem SQLite: " + sqliteUrl);
        System.out.println("Destino H2   : " + h2Url);

        Class.forName("org.sqlite.JDBC");
        Class.forName("org.h2.Driver");

        try (Connection sqliteConn = DriverManager.getConnection(sqliteUrl);
             Connection h2Conn = DriverManager.getConnection(h2Url, H2_USER, H2_PASSWORD)) {

            criarEsquemaH2(h2Conn);

            h2Conn.setAutoCommit(false);
            Map<String, Integer> migrados = new LinkedHashMap<>();

            try {
                limparTabelasDestino(h2Conn);

                migrados.put("parametrosfixos", migrarParametrosFixos(sqliteConn, h2Conn));
                migrados.put("parametrosvariaveis", migrarParametrosVariaveis(sqliteConn, h2Conn));
                migrados.put("planodecontas", migrarPlanoDeContas(sqliteConn, h2Conn));
                migrados.put("historicos", migrarHistoricos(sqliteConn, h2Conn));
                migrados.put("lancamentos", migrarTabelaLancamentos(sqliteConn, h2Conn, "lancamentos"));
                migrados.put("Lancamaux", migrarTabelaLancamentos(sqliteConn, h2Conn, "Lancamaux"));

                h2Conn.commit();
            } catch (Exception e) {
                h2Conn.rollback();
                throw e;
            } finally {
                h2Conn.setAutoCommit(true);
            }

            System.out.println("\n=== Validacao Final (SQLite vs H2) ===");
            System.out.printf("%-22s | %10s | %10s | %s%n", "Tabela", "SQLite", "H2", "Status");
            System.out.println("---------------------------------------------------------------");
            int totalOrigem = 0;
            int totalDestino = 0;
            for (String tabela : migrados.keySet()) {
                int qtdSqlite = contarRegistros(sqliteConn, tabela);
                int qtdH2 = contarRegistros(h2Conn, tabela);
                totalOrigem += qtdSqlite;
                totalDestino += qtdH2;
                String status = (qtdSqlite == qtdH2) ? "OK" : "DIVERGENTE";
                System.out.printf("%-22s | %10d | %10d | %s%n", tabela, qtdSqlite, qtdH2, status);
            }
            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-22s | %10d | %10d | %s%n",
                    "TOTAL", totalOrigem, totalDestino, (totalOrigem == totalDestino ? "OK" : "DIVERGENTE"));

            exibirAmostraDatasH2(h2Conn);
        }
    }

    private static void criarEsquemaH2(Connection h2Conn) throws SQLException {
        try (Statement stmt = h2Conn.createStatement()) {
            for (String ddl : DDL_TABELAS) {
                stmt.execute(ddl);
            }
        }
    }

    private static void limparTabelasDestino(Connection h2Conn) throws SQLException {
        List<String> tabelas = List.of(
                "Lancamaux", "lancamentos", "historicos",
                "planodecontas", "parametrosvariaveis", "parametrosfixos"
        );
        try (Statement stmt = h2Conn.createStatement()) {
            for (String tabela : tabelas) {
                stmt.executeUpdate("DELETE FROM " + tabela);
            }
        }
    }

    private static int migrarParametrosFixos(Connection sqliteConn, Connection h2Conn) throws SQLException {
        String selectSql = """
                SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                       inscricaoestadual, inscricaomunicipal, juntacomercial
                FROM parametrosfixos
                """;
        String insertSql = """
                INSERT INTO parametrosfixos (
                    nomeempresa, endereco, cep, cidade, Estado, CGC,
                    inscricaoestadual, inscricaomunicipal, juntacomercial
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        int count = 0;
        try (PreparedStatement sel = sqliteConn.prepareStatement(selectSql);
             ResultSet rs = sel.executeQuery();
             PreparedStatement ins = h2Conn.prepareStatement(insertSql)) {
            while (rs.next()) {
                ins.setString(1, rs.getString("nomeempresa"));
                ins.setString(2, rs.getString("endereco"));
                ins.setString(3, rs.getString("cep"));
                ins.setString(4, rs.getString("cidade"));
                ins.setString(5, rs.getString("Estado"));
                ins.setString(6, rs.getString("CGC"));
                ins.setString(7, rs.getString("inscricaoestadual"));
                ins.setString(8, rs.getString("inscricaomunicipal"));
                ins.setString(9, rs.getString("juntacomercial"));
                ins.executeUpdate();
                count++;
            }
        }
        return count;
    }

    private static int migrarParametrosVariaveis(Connection sqliteConn, Connection h2Conn) throws SQLException {
        String selectSql = """
                SELECT mascara, ultimaconta, ultimohistorico, ultimaclave,
                       periodocontabilinicio, periodocontabilfim
                FROM parametrosvariaveis
                """;
        String insertSql = """
                INSERT INTO parametrosvariaveis (
                    mascara, ultimaconta, ultimohistorico, ultimaclave,
                    periodocontabilinicio, periodocontabilfim
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;
        int count = 0;
        try (PreparedStatement sel = sqliteConn.prepareStatement(selectSql);
             ResultSet rs = sel.executeQuery();
             PreparedStatement ins = h2Conn.prepareStatement(insertSql)) {
            while (rs.next()) {
                ins.setString(1, rs.getString("mascara"));
                setNullableInt(ins, 2, rs, "ultimaconta");
                setNullableInt(ins, 3, rs, "ultimohistorico");
                setNullableInt(ins, 4, rs, "ultimaclave");
                ins.setString(5, converterDataParaAAAAMMDD(rs.getString("periodocontabilinicio"), true));
                ins.setString(6, converterDataParaAAAAMMDD(rs.getString("periodocontabilfim"), true));
                ins.executeUpdate();
                count++;
            }
        }
        return count;
    }

    private static int migrarPlanoDeContas(Connection sqliteConn, Connection h2Conn) throws SQLException {
        String selectSql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                ORDER BY codigoreduzido
                """;
        String insertSql = """
                INSERT INTO planodecontas (
                    codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                    SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                    SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        int count = 0;
        try (PreparedStatement sel = sqliteConn.prepareStatement(selectSql);
             ResultSet rs = sel.executeQuery();
             PreparedStatement ins = h2Conn.prepareStatement(insertSql)) {
            while (rs.next()) {
                ins.setInt(1, rs.getInt("codigoreduzido"));
                ins.setString(2, rs.getString("TIPODECONTA"));
                ins.setString(3, rs.getString("CODIGODECLASSIFICACAO"));
                ins.setString(4, rs.getString("NOMEDACONTA"));
                setNullableInt(ins, 5, rs, "SALDOINICIACAO");
                setNullableInt(ins, 6, rs, "GRAU");
                ins.setString(7, converterDataParaAAAAMMDD(rs.getString("DATAINIC"), true));
                ins.setString(8, converterDataParaAAAAMMDD(rs.getString("DATAFIN"), true));
                setNullableDecimal(ins, 9, rs.getString("SALDINICDEB"));
                setNullableDecimal(ins, 10, rs.getString("SALDINICCRED"));
                setNullableDecimal(ins, 11, rs.getString("MOVDEB"));
                setNullableDecimal(ins, 12, rs.getString("MOVCRED"));
                setNullableDecimal(ins, 13, rs.getString("SALDFINDEB"));
                setNullableDecimal(ins, 14, rs.getString("SALDFINCRED"));
                ins.executeUpdate();
                count++;
            }
        }
        return count;
    }

    private static int migrarHistoricos(Connection sqliteConn, Connection h2Conn) throws SQLException {
        String selectSql = "SELECT codigohistorico, textohistorico FROM historicos ORDER BY codigohistorico";
        String insertSql = "INSERT INTO historicos (codigohistorico, textohistorico) VALUES (?, ?)";
        int count = 0;
        try (PreparedStatement sel = sqliteConn.prepareStatement(selectSql);
             ResultSet rs = sel.executeQuery();
             PreparedStatement ins = h2Conn.prepareStatement(insertSql)) {
            while (rs.next()) {
                ins.setInt(1, rs.getInt("codigohistorico"));
                ins.setString(2, rs.getString("textohistorico"));
                ins.executeUpdate();
                count++;
            }
        }
        return count;
    }

    private static int migrarTabelaLancamentos(Connection sqliteConn, Connection h2Conn, String tabela)
            throws SQLException {
        String selectSql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo,
                       creditoreduzido, creditolongo, valordebito, valorcredito,
                       codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM %s
                ORDER BY clave
                """.formatted(tabela);
        String insertSql = """
                INSERT INTO %s (
                    clave, datalancam, debitoreduzido, debitolongo,
                    creditoreduzido, creditolongo, valordebito, valorcredito,
                    codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """.formatted(tabela);
        int count = 0;
        try (PreparedStatement sel = sqliteConn.prepareStatement(selectSql);
             ResultSet rs = sel.executeQuery();
             PreparedStatement ins = h2Conn.prepareStatement(insertSql)) {
            while (rs.next()) {
                ins.setInt(1, rs.getInt("clave"));
                ins.setString(2, converterDataParaAAAAMMDD(rs.getString("datalancam"), false));
                ins.setInt(3, rs.getInt("debitoreduzido"));
                ins.setString(4, rs.getString("debitolongo"));
                ins.setInt(5, rs.getInt("creditoreduzido"));
                ins.setString(6, rs.getString("creditolongo"));
                ins.setBigDecimal(7, parseDecimalObrigatorio(rs.getString("valordebito")));
                ins.setBigDecimal(8, parseDecimalObrigatorio(rs.getString("valorcredito")));
                ins.setInt(9, rs.getInt("codigohistorico"));
                ins.setString(10, rs.getString("complemento"));
                ins.setInt(11, rs.getInt("naoprimeiraformula"));
                ins.setString(12, rs.getString("nomecontadebito"));
                ins.setString(13, rs.getString("nomecontacredito"));
                ins.setString(14, rs.getString("textocodigohistorio"));
                ins.setString(15, rs.getString("valorpartida"));
                ins.executeUpdate();
                count++;
            }
        }
        return count;
    }

    private static String converterDataParaAAAAMMDD(String valorBruto, boolean permiteNulo) {
        if (valorBruto == null || valorBruto.isBlank()) {
            if (permiteNulo) {
                return null;
            }
            throw new IllegalArgumentException("Data obrigatoria ausente ou vazia.");
        }
        String limpo = valorBruto.trim();
        for (DateTimeFormatter fmt : FORMATOS_ORIGEM) {
            try {
                LocalDate data = LocalDate.parse(limpo, fmt);
                return data.format(FORMATO_DESTINO);
            } catch (DateTimeParseException ignored) {
                // tenta proximo formato
            }
        }
        throw new IllegalArgumentException("Formato de data nao reconhecido ou data invalida: '" + valorBruto + "'");
    }

    private static BigDecimal parseDecimalObrigatorio(String valor) {
        if (valor == null || valor.isBlank()) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        String normalizado = valor.trim().replace(",", ".");
        return new BigDecimal(normalizado).setScale(2, RoundingMode.HALF_UP);
    }

    private static void setNullableDecimal(PreparedStatement ps, int idx, String valor) throws SQLException {
        if (valor == null || valor.isBlank()) {
            ps.setNull(idx, Types.DECIMAL);
        } else {
            ps.setBigDecimal(idx, parseDecimalObrigatorio(valor));
        }
    }

    private static void setNullableInt(PreparedStatement ps, int idx, ResultSet rs, String col) throws SQLException {
        int val = rs.getInt(col);
        if (rs.wasNull()) {
            ps.setNull(idx, Types.INTEGER);
        } else {
            ps.setInt(idx, val);
        }
    }

    private static int contarRegistros(Connection conn, String tabela) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM " + tabela);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private static void exibirAmostraDatasH2(Connection h2Conn) throws SQLException {
        System.out.println("\n=== Amostra de Datas Convertidas no H2 (AAAAMMDD) ===");
        try (Statement st = h2Conn.createStatement()) {
            try (ResultSet rs = st.executeQuery(
                    "SELECT periodocontabilinicio, periodocontabilfim FROM parametrosvariaveis")) {
                if (rs.next()) {
                    System.out.println("parametrosvariaveis : inicio=" + rs.getString(1)
                            + ", fim=" + rs.getString(2));
                }
            }
            try (ResultSet rs = st.executeQuery(
                    "SELECT MIN(DATAINIC), MAX(DATAFIN) FROM planodecontas")) {
                if (rs.next()) {
                    System.out.println("planodecontas       : min(DATAINIC)=" + rs.getString(1)
                            + ", max(DATAFIN)=" + rs.getString(2));
                }
            }
            try (ResultSet rs = st.executeQuery(
                    "SELECT MIN(datalancam), MAX(datalancam) FROM lancamentos")) {
                if (rs.next()) {
                    System.out.println("lancamentos         : min=" + rs.getString(1)
                            + ", max=" + rs.getString(2));
                }
            }
            try (ResultSet rs = st.executeQuery(
                    "SELECT MIN(datalancam), MAX(datalancam) FROM Lancamaux")) {
                if (rs.next()) {
                    System.out.println("Lancamaux           : min=" + rs.getString(1)
                            + ", max=" + rs.getString(2));
                }
            }
        }
    }
}
