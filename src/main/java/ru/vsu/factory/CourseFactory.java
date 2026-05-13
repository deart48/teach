package ru.vsu.factory;

import ru.vsu.model.Course;

public interface CourseFactory {
    Course create(String title, int hours);
}
