package ru.vsu.repository.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class JdbcSchema {
    private JdbcSchema() {
    }

    public static void ensure(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS teacher (
                        id TEXT PRIMARY KEY,
                        name TEXT NOT NULL,
                        age INTEGER NOT NULL
                    )""");
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS course (
                        id TEXT PRIMARY KEY,
                        title TEXT NOT NULL,
                        hours INTEGER NOT NULL
                    )""");
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS teacher_course (
                        teacher_id TEXT NOT NULL REFERENCES teacher(id) ON DELETE CASCADE,
                        course_id TEXT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
                        PRIMARY KEY (teacher_id, course_id)
                    )""");
        }
    }
}
