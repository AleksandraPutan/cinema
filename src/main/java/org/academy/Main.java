package org.academy;

import org.academy.controller.PersonController;
import org.academy.controller.WelcomeController;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.repository.impl.FilmRepositoryImpl;
import org.academy.repository.impl.PersonRepositoryImpl;
import org.academy.repository.impl.TicketRepositoryImpl;
import org.academy.service.FilmService;
import org.academy.service.PersonService;
import org.academy.service.impl.FilmServiceImpl;
import org.academy.service.impl.PersonServiceImpl;
import org.academy.service.impl.TicketServiceImpl;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PersonRepositoryImpl personRepository = new PersonRepositoryImpl();
        PersonService personService = new PersonServiceImpl(personRepository);
        PersonController personController = new PersonController(personService);
        WelcomeController welcomeController = new WelcomeController(personController);
        //welcomeController.start();
        FilmService filmService = new FilmServiceImpl();
        Film film = filmService.create("Tangled", LocalDateTime.of(2026, 12, 10, 18, 30));
        FilmRepositoryImpl filmRepository = new FilmRepositoryImpl();
        //filmRepository.create(film);
        Integer filmId = filmRepository.getIdByNameAndDate(film);
        TicketRepositoryImpl ticketRepository = new TicketRepositoryImpl();
        //ticketRepository.createAllFilmTickets(film.getTickets(),filmId);
        List<Ticket> ticketList = ticketRepository.getFreeTicketsList(film);
        TicketServiceImpl ticketService = new TicketServiceImpl();
        ticketService.readAllTicketsList(ticketList);


    }
}