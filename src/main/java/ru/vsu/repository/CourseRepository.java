package ru.vsu.repository;

import ru.vsu.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    void save(Course course);
    List<Course> findAll();
    Optional<Course> findById(String id);
    void deleteById(String id);
}
