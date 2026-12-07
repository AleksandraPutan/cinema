package org.academy.service.impl;

import org.academy.entity.Ticket;
import org.academy.service.TicketService;

import java.util.ArrayList;
import java.util.List;

public class TicketServiceImpl implements TicketService {
    @Override
    public List<Ticket> createTicketsList(String filmName) {
        List<Ticket> ticketsList = new ArrayList<>();

        for (int i = 0; i < 33; i++) {
            Ticket ticket = new Ticket(filmName, i + 1, 23.0);
            ticketsList.add(i, ticket);
        }

        return ticketsList;
    }

    @Override
    public void readAllTicketsList(List<Ticket> ticketsList) {
        for (Ticket ticket : ticketsList) {
            System.out.println(ticket);
        }
    }

    @Override
    public void readFreeTicketsList(List<Ticket> ticketsList) {
        for (Ticket ticket : ticketsList) {
            if(!ticket.isBought()){
                System.out.println(ticket);
            }
        }
    }

    @Override
    public void buyTicket(Ticket ticket) {

    }

}
