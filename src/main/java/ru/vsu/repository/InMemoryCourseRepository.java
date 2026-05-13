package ru.vsu.repository;

import ru.vsu.model.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryCourseRepository implements CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    @Override
    public void save(Course course) {
        findById(course.getId()).ifPresentOrElse(
            c -> {
                c.setTitle(course.getTitle());
                c.setHours(course.getHours());
            },
            () -> courses.add(course)
        );
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public Optional<Course> findById(String id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    @Override
    public void deleteById(String id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}
