package ru.vsu.factory;

import ru.vsu.model.Teacher;

public class DefaultTeacherFactory implements TeacherFactory {
    private final IdGenerator idGenerator;

    public DefaultTeacherFactory() {
        this(new UuidIdGenerator());
    }

    public DefaultTeacherFactory(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    @Override
    public Teacher create(String name, int age) {
        return Teacher.builder()
                .id(idGenerator.nextId())
                .name(name)
                .age(age)
                .build();
    }
}
