
package br.edu.ifsuldeminas.pedro.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    // Nome do banco criado no Railway
    private static final String DB_NAME = "lanchonetedb";

    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException(
                "Driver do banco de dados não encontrado: " + ex.getMessage()
            );
        }
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {

        String host = System.getenv("MYSQLHOST");
        String port = System.getenv("MYSQLPORT");
        String user = System.getenv("MYSQLUSER");
        String password = System.getenv("MYSQLPASSWORD");

        if (host == null || port == null ||
            user == null || password == null) {
            throw new SQLException(
                "Variáveis de conexão com o banco não configuradas."
            );
        }

        String url = "jdbc:mysql://" + host + ":" + port + "/"
                + DB_NAME
                + "?useSSL=false&allowPublicKeyRetrieval=true"
                + "&serverTimezone=UTC";

        return DriverManager.getConnection(url, user, password);
    }

    public PreparedStatement getPreparedStatement(String sql)
            throws SQLException {

        Connection con = getConnection();

        return con.prepareStatement(
            sql,
            PreparedStatement.RETURN_GENERATED_KEYS
        );
    }
}
