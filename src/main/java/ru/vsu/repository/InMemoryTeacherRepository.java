package ru.vsu.repository;

import ru.vsu.model.Teacher;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryTeacherRepository implements TeacherRepository {
    private final List<Teacher> teachers = new ArrayList<>();

    @Override
    public void save(Teacher teacher) {
        findById(teacher.getId()).ifPresentOrElse(
            t -> {
                t.setName(teacher.getName());
                t.setAge(teacher.getAge());
            },
            () -> teachers.add(teacher)
        );
    }

    @Override
    public List<Teacher> findAll() {
        return new ArrayList<>(teachers);
    }

    @Override
    public Optional<Teacher> findById(String id) {
        return teachers.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    @Override
    public void deleteById(String id) {
        teachers.removeIf(t -> t.getId().equals(id));
    }
}
