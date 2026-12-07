package org.academy.service;

import org.academy.entity.Ticket;

import java.util.List;

public interface TicketService {
    /**
     * Создание списка билетов
     * @param filmName
     * @return List tickets
     */
    List<Ticket> createTicketsList(String filmName);

    /**
     * Чтение списка билетов
     * @param ticketsList
     */
    void readAllTicketsList(List<Ticket> ticketsList);

    /**
     * Чтение не купленных билетов
     * @param ticketsList
     */
    void readFreeTicketsList(List<Ticket> ticketsList);

    void buyTicket(Ticket ticket);

}
