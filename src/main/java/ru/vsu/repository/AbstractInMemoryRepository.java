package ru.vsu.repository;

import ru.vsu.model.Identifiable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class AbstractInMemoryRepository<T extends Identifiable> implements Repository<T> {
    private final List<T> entities = new ArrayList<>();

    @Override
    public void save(T entity) {
        for (int i = 0; i < entities.size(); i++) {
            if (entities.get(i).getId().equals(entity.getId())) {
                entities.set(i, entity);
                return;
            }
        }
        entities.add(entity);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(entities);
    }

    @Override
    public Optional<T> findById(String id) {
        return entities.stream().filter(entity -> entity.getId().equals(id)).findFirst();
    }

    @Override
    public void deleteById(String id) {
        entities.removeIf(entity -> entity.getId().equals(id));
    }
}
