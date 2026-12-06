package org.academy.service;

import org.academy.entity.Film;
import org.academy.entity.Ticket;

import java.time.LocalDateTime;
import java.util.List;

public interface FilmService {
    Film create(String name, LocalDateTime localDateTime);
}
