package ru.vsu.factory;

import ru.vsu.repository.jdbc.JdbcConnectionFactory;
import ru.vsu.repository.jdbc.JdbcCourseRepository;
import ru.vsu.repository.jdbc.JdbcSchema;
import ru.vsu.repository.jdbc.JdbcTeacherRepository;
import ru.vsu.service.EducationService;
import ru.vsu.ui.ConsoleUI;

import java.sql.Connection;
import java.sql.SQLException;

public final class EducationApplicationFactory {

    public ConsoleUI createConsoleUi() {
        String jdbcUrl = System.getProperty("teach.jdbc.url", "jdbc:sqlite:teach.db");
        JdbcConnectionFactory connections = new JdbcConnectionFactory(jdbcUrl);
        initSchema(connections);

        IdGenerator idGenerator = new UuidIdGenerator();
        var courseRepo = new JdbcCourseRepository(connections);
        var teacherRepo = new JdbcTeacherRepository(connections);
        var teacherFactory = new DefaultTeacherFactory(idGenerator);
        var courseFactory = new DefaultCourseFactory(idGenerator);
        var service = new EducationService(teacherRepo, courseRepo, teacherFactory, courseFactory);
        return new ConsoleUI(service);
    }

    private static void initSchema(JdbcConnectionFactory connections) {
        try (Connection connection = connections.open()) {
            JdbcSchema.ensure(connection);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
