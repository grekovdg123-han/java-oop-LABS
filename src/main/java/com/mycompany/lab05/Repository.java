package com.mycompany.lab05;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Repository<T> {
    private final Map<Long, T> storage = new LinkedHashMap<>();
    private long nextId = 1;

    public long save(T entity) {
        if (entity == null) throw new IllegalArgumentException("Объект не может быть null");
        long id = nextId++;
        storage.put(id, entity);
        return id;
    }

    public T findById(long id) { return storage.get(id); }
    public boolean delete(long id) { return storage.remove(id) != null; }
    public List<T> findAll() { return new ArrayList<>(storage.values()); }
}
