package org.academy.service;

import org.academy.entity.Person;

public interface PersonService {

    /**
     * Метод регистрации нового пользователя
     * @param person (новый пользователь)
     */
    void create(Person person);

    /**
     * Метод входа
     * @param person
     */
    void check(Person person);

}
