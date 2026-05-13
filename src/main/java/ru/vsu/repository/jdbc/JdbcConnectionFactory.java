package ru.vsu.repository.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class JdbcConnectionFactory {
    private final String jdbcUrl;

    public JdbcConnectionFactory(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public Connection open() throws SQLException {
        Connection connection = DriverManager.getConnection(jdbcUrl);
        applySqlitePragma(connection);
        return connection;
    }

    private static void applySqlitePragma(Connection connection) throws SQLException {
        DatabaseMetaData meta = connection.getMetaData();
        if (meta != null && meta.getURL() != null && meta.getURL().startsWith("jdbc:sqlite:")) {
            try (Statement statement = connection.createStatement()) {
                statement.execute("PRAGMA foreign_keys = ON");
            }
        }
    }
}
