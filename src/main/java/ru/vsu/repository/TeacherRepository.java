package ru.vsu.repository;

import ru.vsu.model.Teacher;
import java.util.List;
import java.util.Optional;

public interface TeacherRepository {
    void save(Teacher teacher);
    List<Teacher> findAll();
    Optional<Teacher> findById(String id);
    void deleteById(String id);
}
