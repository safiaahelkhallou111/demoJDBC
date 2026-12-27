package org.example.dao;

import java.util.List;

public interface Dao<T> {
    T save(T obj);
    T update(T obj);
    T findById(int id);
    void remove(T obj);
    List<T> getAll();
}
