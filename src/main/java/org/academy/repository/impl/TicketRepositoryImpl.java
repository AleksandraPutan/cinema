package org.academy.repository.impl;

import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.repository.CrudRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketRepositoryImpl implements CrudRepository<Ticket, Integer> {
    private static final String CREATE_All_TICKET_SQL = "INSERT INTO ticket (film_name,film_id,seat_number,cost) VALUES (?,?,?,?)";
    private static final String GET_FREE_TICKETS_SQL = "SELECT * FROM ticket WHERE film_id =? AND is_bought =?";

    @Override
    public boolean create(Ticket ticket) {
        return false;
    }

    public boolean createAllFilmTickets(List<Ticket> ticketList, Integer filmId) {
        int i = 1;
        try (Connection connection = ConnectionManager.open()) {
            for (Ticket ticket : ticketList) {
                PreparedStatement statement = connection.prepareStatement(CREATE_All_TICKET_SQL);
                statement.setString(1, ticket.getFilmName());
                statement.setInt(2, filmId);
                statement.setInt(3, i++);
                statement.setDouble(4, 23.0);
                statement.execute();
            }
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Ticket getById(Integer integer) {
        return null;
    }

    @Override
    public List<Ticket> getAll() {
        return List.of();
    }

    public List<Ticket> getFreeTicketsList(Film film){
        try(Connection connection = ConnectionManager.open()) {
            List<Ticket> ticketList = new ArrayList<>();
            PreparedStatement statement = connection.prepareStatement(GET_FREE_TICKETS_SQL);
            statement.setInt(1,film.getId());
            statement.setBoolean(2,false);
            ResultSet result = statement.executeQuery();
            while (result.next()){
                Integer id = result.getInt("id");
                String filmName = result.getString("film_name");
                Integer seatNumber = result.getInt("seat_number");
                Double cost = result.getDouble("cost");
                Ticket ticket = new Ticket(id,filmName,seatNumber,cost);
                ticketList.add(ticket);
            }
            return ticketList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    };

    @Override
    public Ticket update(Ticket entity) {
        return null;
    }

    @Override
    public Ticket delete(Integer integer) {
        return null;
    }
}
