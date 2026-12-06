package org.academy.repository.impl;

import org.academy.entity.Person;
import org.academy.repository.PersonRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonRepositoryImpl implements PersonRepository {
    private static final String CREATE_PERSON_SQL = "INSERT INTO person (username,password,email) VALUES (?,?,?)";
    private static final String GET_ALL_PEOPLE_SQL = "SELECT * FROM person";
    private static final String GET_PERSON_BY_ID_SQL = "SELECT * FROM person WHERE id =?";
    private static final String GET_PERSON_LOGIN = "SELECT * FROM person WHERE username =? AND password = ?" ;
    @Override
    public boolean create(Person person) {
        try(Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_PERSON_SQL);
            statement.setString(1, person.getUsername());
            statement.setString(2, person.getPassword());
            statement.setString(3, person.getEmail());
            statement.execute();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Person getById(Integer personId) {
        try(Connection connection = ConnectionManager.open()) {
            Person person;
            PreparedStatement statement = connection.prepareStatement(GET_PERSON_BY_ID_SQL);
            statement.setInt(1,personId);
            ResultSet result = statement.executeQuery();
            if (result.next()){
                String username = result.getString("username");
                String email = result.getString("email");
                return new Person(personId,username,email);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Person> getAll() {
        try(Connection connection = ConnectionManager.open()) {
            List<Person> people = new ArrayList<>();
            PreparedStatement statement = connection.prepareStatement(GET_ALL_PEOPLE_SQL);
            ResultSet result = statement.executeQuery();
            while (result.next()){
                Integer id = result.getInt("id");
                String username = result.getString("username");
                String email = result.getString("email");
                Person person = new Person(id,username,email);
                people.add(person);
            }
            return people;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Person update(Person person) {
        return null;
    }

    @Override
    public Person delete(Integer personId) {
        return null;
    }

    @Override
    public Person getByUsername(String username) {
        return null;
    }

    @Override
    public Integer login(Person person) {
        try(Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_PERSON_LOGIN);
            statement.setString(1,person.getUsername());
            statement.setString(2,person.getPassword());
            ResultSet result = statement.executeQuery();
            if (result.next()){
                System.out.println("Пользователь найден");
                Integer id = result.getInt("id");
                return id;
            }
            else{
                System.out.println("Пользователь не найден");
                return null;//ошибка
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Person deleteByUsername(String username) {
        return null;
    }
}
