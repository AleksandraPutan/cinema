package org.academy.repository;

import org.academy.entity.Person;

public interface PersonRepository extends CrudRepository<Person,Integer>{

    Person getByUsername(String username);
    Integer login(Person person);

    Person deleteByUsername(String username);

}
