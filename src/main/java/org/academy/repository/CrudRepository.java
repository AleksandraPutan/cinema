package org.academy.repository;

import java.util.List;

public interface CrudRepository<T,ID> {

    boolean create(T entity);

    T getById(ID id);

    List<T> getAll();

    T update(T entity);

    T delete(ID id);

}
