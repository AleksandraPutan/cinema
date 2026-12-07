package org.academy.repository.impl;

import org.academy.entity.Film;
import org.academy.repository.CrudRepository;
import org.academy.util.ConnectionManager;

import java.sql.*;
import java.util.List;

public class FilmRepositoryImpl implements CrudRepository<Film, Integer> {
    private static final String CREATE_PERSON_SQL = "INSERT INTO film (name,local_date_time) VALUES (?,?)";
    private static final String GET_FILM_ID_BY_NAME_AND_DATE_SQL = "SELECT * FROM film WHERE  name=? AND local_date_time =?";

    @Override
    public boolean create(Film film) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_PERSON_SQL);
            statement.setString(1, film.getName());
            statement.setTimestamp(2, Timestamp.valueOf(film.getLocalDateTime()));
            statement.execute();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public Integer getIdByNameAndDate(Film film) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_FILM_ID_BY_NAME_AND_DATE_SQL);
            statement.setString(1, film.getName());
            statement.setTimestamp(2, Timestamp.valueOf(film.getLocalDateTime()));
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                Integer id = result.getInt("id");
                film.setId(id);
                return id;
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Film getById(Integer integer) {
        return null;
    }

    @Override
    public List<Film> getAll() {
        return List.of();
    }

    @Override
    public Film update(Film entity) {
        return null;
    }

    @Override
    public Film delete(Integer integer) {
        return null;
    }
}
