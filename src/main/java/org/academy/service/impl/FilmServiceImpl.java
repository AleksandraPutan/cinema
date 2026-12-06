package org.academy.service.impl;

import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.repository.impl.TicketRepositoryImpl;
import org.academy.service.FilmService;

import java.time.LocalDateTime;
import java.util.List;

public class FilmServiceImpl implements FilmService {

    @Override
    public Film create(String name, LocalDateTime localDateTime) {
        TicketServiceImpl ticketService = new TicketServiceImpl();
        List<Ticket> ticketList = ticketService.createTicketsList(name);
        Film film = new Film(name, localDateTime, ticketService.createTicketsList(name));
        TicketRepositoryImpl ticketRepository = new TicketRepositoryImpl();
        return film;
    }
}
