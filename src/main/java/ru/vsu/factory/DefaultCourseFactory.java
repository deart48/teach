package ru.vsu.factory;

import ru.vsu.model.Course;

public class DefaultCourseFactory implements CourseFactory {
    private final IdGenerator idGenerator;

    public DefaultCourseFactory() {
        this(new UuidIdGenerator());
    }

    public DefaultCourseFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    @Override
    public Course create(String title, int hours) {
        return Course.builder()
                .id(idGenerator.nextId())
                .title(title)
                .hours(hours)
                .build();
    }
}
