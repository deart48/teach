package ru.vsu.repository.jdbc;

import ru.vsu.model.Course;
import ru.vsu.model.Teacher;
import ru.vsu.repository.TeacherRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class JdbcTeacherRepository implements TeacherRepository {
    private final JdbcConnectionFactory connections;

    public JdbcTeacherRepository(JdbcConnectionFactory connections) {
        this.connections = connections;
    }

    @Override
    public void save(Teacher teacher) {
        String upsertTeacher = """
                INSERT INTO teacher (id, name, age)
                VALUES (?, ?, ?)
                ON CONFLICT(id) DO UPDATE SET name = excluded.name, age = excluded.age
                """;
        try (Connection connection = connections.open()) {
            connection.setAutoCommit(false);
            try {
                try (PreparedStatement ps = connection.prepareStatement(upsertTeacher)) {
                    ps.setString(1, teacher.getId());
                    ps.setString(2, teacher.getName());
                    ps.setInt(3, teacher.getAge());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = connection.prepareStatement(
                        "DELETE FROM teacher_course WHERE teacher_id = ?")) {
                    ps.setString(1, teacher.getId());
                    ps.executeUpdate();
                }
                String link = "INSERT INTO teacher_course (teacher_id, course_id) VALUES (?, ?)";
                try (PreparedStatement ps = connection.prepareStatement(link)) {
                    for (Course course : teacher.getCourses()) {
                        ps.setString(1, teacher.getId());
                        ps.setString(2, course.getId());
                        ps.addBatch();
                    }
                    ps.executeBatch();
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

    @Override
    public List<Teacher> findAll() {
        String sql = """
                SELECT t.id AS tid, t.name AS tname, t.age AS tage,
                       c.id AS cid, c.title AS ctitle, c.hours AS chours
                FROM teacher t
                LEFT JOIN teacher_course tc ON tc.teacher_id = t.id
                LEFT JOIN course c ON c.id = tc.course_id
                ORDER BY t.id, c.id
                """;
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            Map<String, TeacherAccumulator> byId = new LinkedHashMap<>();
            while (rs.next()) {
                String tid = rs.getString("tid");
                String tname = rs.getString("tname");
                int tage = rs.getInt("tage");
                TeacherAccumulator acc = byId.computeIfAbsent(tid, key -> new TeacherAccumulator(key, tname, tage));
                String cid = rs.getString("cid");
                if (cid != null) {
                    acc.courses.add(new Course(cid, rs.getString("ctitle"), rs.getInt("chours")));
                }
            }
            List<Teacher> list = new ArrayList<>(byId.size());
            for (TeacherAccumulator acc : byId.values()) {
                list.add(Teacher.builder()
                        .id(acc.id)
                        .name(acc.name)
                        .age(acc.age)
                        .courses(acc.courses)
                        .build());
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Teacher> findById(String id) {
        return loadTeacher(id);
    }

    private Optional<Teacher> loadTeacher(String id) {
        String sql = "SELECT id, name, age FROM teacher WHERE id = ?";
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                String name = rs.getString("name");
                int age = rs.getInt("age");
                List<Course> linked = new ArrayList<>();
                String q = """
                        SELECT c.id, c.title, c.hours
                        FROM teacher_course tc
                        JOIN course c ON c.id = tc.course_id
                        WHERE tc.teacher_id = ?
                        ORDER BY c.id
                        """;
                try (PreparedStatement ps2 = connection.prepareStatement(q)) {
                    ps2.setString(1, id);
                    try (ResultSet rs2 = ps2.executeQuery()) {
                        while (rs2.next()) {
                            linked.add(new Course(rs2.getString("id"), rs2.getString("title"), rs2.getInt("hours")));
                        }
                    }
                }
                return Optional.of(Teacher.builder()
                        .id(id)
                        .name(name)
                        .age(age)
                        .courses(linked)
                        .build());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(String id) {
        String sql = "DELETE FROM teacher WHERE id = ?";
        try (Connection connection = connections.open();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static final class TeacherAccumulator {
        final String id;
        final String name;
        final int age;
        final List<Course> courses = new ArrayList<>();

        TeacherAccumulator(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }
}
