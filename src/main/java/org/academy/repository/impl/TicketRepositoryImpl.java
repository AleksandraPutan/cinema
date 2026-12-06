package org.academy.repository.impl;

import org.academy.entity.Ticket;
import org.academy.repository.CrudRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class TicketRepositoryImpl implements CrudRepository<Ticket, Integer> {
    private static final String CREATE_All_TICKET_SQL = "INSERT INTO ticket (filmName,filmId,seatNumber,cost) VALUES (?,?,?,?)";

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

    @Override
    public Ticket update(Ticket entity) {
        return null;
    }

    @Override
    public Ticket delete(Integer integer) {
        return null;
    }
}
