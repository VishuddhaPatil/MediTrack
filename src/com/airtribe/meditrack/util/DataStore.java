
package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore<T> {

    private final Map<Integer, T> data = new HashMap<>();

    // Add an entity.
    public void add(int id, T entity) {
        if (entity == null) {
            throw new InvalidDataException(
                    "Cannot store a null entity."
            );
        }

        if (data.containsKey(id)) {
            throw new InvalidDataException(
                    "Entity with ID " + id + " already exists."
            );
        }

        data.put(id, entity);
    }

    // Find an entity by ID.
    public T findById(int id) {
        return data.get(id);
    }

    // Return all entities.
    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    // Update an existing entity.
    public void update(int id, T entity) {
        if (entity == null) {
            throw new InvalidDataException(
                    "Cannot update with a null entity."
            );
        }

        if (!data.containsKey(id)) {
            throw new InvalidDataException(
                    "Entity with ID " + id + " does not exist."
            );
        }

        data.put(id, entity);
    }

    // Delete an entity.
    public boolean delete(int id) {
        return data.remove(id) != null;
    }

    // Check whether an ID exists.
    public boolean exists(int id) {
        return data.containsKey(id);
    }

    // Return the number of stored entities.
    public int size() {
        return data.size();
    }
}
