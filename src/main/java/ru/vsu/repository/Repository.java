package ru.vsu.repository;

import ru.vsu.model.Identifiable;

import java.util.List;
import java.util.Optional;

public interface Repository<T extends Identifiable> {
    void save(T entity);
    List<T> findAll();
    Optional<T> findById(String id);
    void deleteById(String id);
}
