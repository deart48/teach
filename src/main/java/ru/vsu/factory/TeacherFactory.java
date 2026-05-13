package ru.vsu.factory;

import ru.vsu.model.Teacher;

public interface TeacherFactory {
    Teacher create(String name, int age);
}
