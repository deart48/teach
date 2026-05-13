package ru.vsu.repository.jdbc;

import ru.vsu.model.Course;
import ru.vsu.repository.CourseRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class JdbcCourseRepository implements CourseRepository {
    private final JdbcConnectionFactory connections;

    public JdbcCourseRepository(JdbcConnectionFactory connections) {
        this.connections = connections;
    }

    @Override
    public void save(Course course) {
        String sql = """
                INSERT INTO course (id, title, hours)
                VALUES (?, ?, ?)
                ON CONFLICT(id) DO UPDATE SET title = excluded.title, hours = excluded.hours
                """;
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, course.getId());
            ps.setString(2, course.getTitle());
            ps.setInt(3, course.getHours());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Course> findAll() {
        String sql = "SELECT id, title, hours FROM course ORDER BY id";
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Course> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Course> findById(String id) {
        String sql = "SELECT id, title, hours FROM course WHERE id = ?";
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(String id) {
        try (Connection connection = connections.open()) {
            connection.setAutoCommit(false);
            try {
                try (PreparedStatement ps = connection.prepareStatement(
                        "DELETE FROM teacher_course WHERE course_id = ?")) {
                    ps.setString(1, id);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = connection.prepareStatement("DELETE FROM course WHERE id = ?")) {
                    ps.setString(1, id);
                    ps.executeUpdate();
                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static Course mapRow(ResultSet rs) throws SQLException {
        return new Course(rs.getString("id"), rs.getString("title"), rs.getInt("hours"));
    }
}
