package com.mycompany.lab06;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApartmentRepository {
    private static final Logger log = LoggerFactory.getLogger(ApartmentRepository.class);
    private final Map<Long, Apartment> storage = new LinkedHashMap<>();
    private long nextId = 1;

    public long save(Apartment apartment) {
        if (apartment == null) {
            log.error("Попытка сохранить null вместо квартиры");
            throw new InvalidApartmentDataException("Квартира не может быть null");
        }
        long id = nextId++;
        apartment.setId(id);
        storage.put(id, apartment);
        log.info("Квартира сохранена: id={}, адрес={}, площадь={} м²", id,
            apartment.getAddress(), apartment.getArea());
        return id;
    }

    public Apartment findById(long id) throws ApartmentNotFoundException {
        Apartment apartment = storage.get(id);
        if (apartment == null) {
            log.warn("Квартира с id={} не найдена", id);
            throw new ApartmentNotFoundException("Квартира с id " + id + " не найдена");
        }
        log.debug("Квартира с id={} найдена", id);
        return apartment;
    }

    public boolean delete(long id) {
        Apartment removed = storage.remove(id);
        if (removed == null) {
            log.warn("Невозможно удалить квартиру с id={}: не найдена", id);
            return false;
        }
        log.info("Квартира удалена: id={}", id);
        return true;
    }

    public List<Apartment> findAll() { return new ArrayList<>(storage.values()); }
}
