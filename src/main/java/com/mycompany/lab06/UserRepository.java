package com.mycompany.lab06;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserRepository {
    private static final Logger log = LoggerFactory.getLogger(UserRepository.class);
    private final Map<Long, User> storage = new LinkedHashMap<>();
    private long nextId = 1;

    public long save(User user) {
        if (user == null) {
            log.error("Попытка сохранить null вместо пользователя");
            throw new InvalidUserDataException("Пользователь не может быть null");
        }
        long id = nextId++;
        user.setId(id);
        storage.put(id, user);
        log.info("Пользователь сохранён: id={}, username={}", id, user.getUsername());
        return id;
    }

    public User findById(long id) throws UserNotFoundException {
        User user = storage.get(id);
        if (user == null) {
            log.warn("Пользователь с id={} не найден", id);
            throw new UserNotFoundException("Пользователь с id " + id + " не найден");
        }
        log.debug("Пользователь с id={} найден", id);
        return user;
    }

    public boolean delete(long id) {
        User removed = storage.remove(id);
        if (removed == null) {
            log.warn("Невозможно удалить пользователя с id={}: не найден", id);
            return false;
        }
        log.info("Пользователь удалён: id={}", id);
        return true;
    }

    public List<User> findAll() { return new ArrayList<>(storage.values()); }
}
