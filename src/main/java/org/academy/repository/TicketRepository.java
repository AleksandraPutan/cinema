package org.academy.repository;

import org.academy.entity.Film;
import org.academy.entity.Ticket;

import java.util.List;

public interface TicketRepository extends CrudRepository<Ticket,Integer> {

    boolean createAllFilmTickets(List<Ticket> ticketList, Integer filmId);

    List<Ticket> getFreeTicketsList(Film film);
}
