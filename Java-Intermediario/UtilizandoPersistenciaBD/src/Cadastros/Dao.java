
package Cadastros;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dao {

    protected Connection con;

    public void open() throws SQLException {
        String url = System.getenv().getOrDefault(
                "DB_URL",
                "jdbc:mysql://localhost:3306/cadastros?createDatabaseIfNotExist=true&serverTimezone=UTC");
        String user = System.getenv().getOrDefault("DB_USER", "root");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "root");

        try {
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException ex) {
            System.err.println("Nao foi possivel conectar ao MySQL: " + ex.getMessage());
            System.err.println("Confira se o MySQL esta iniciado e se DB_URL, DB_USER e DB_PASSWORD estao corretos.");
            throw ex;
        }
    }

    public void criarTabelaPessoa() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS pessoa (
                    idPessoa INT PRIMARY KEY,
                    nomePessoa VARCHAR(100) NOT NULL,
                    email VARCHAR(150) NOT NULL
                )
                """;
        try (var statement = con.createStatement()) {
            statement.executeUpdate(sql);
        }
    }

    public void close() throws SQLException {
        if (con != null && !con.isClosed()) {
            con.close();
        }
    }
}
