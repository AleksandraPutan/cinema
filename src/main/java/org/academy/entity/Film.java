package org.academy.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Film {
    private Integer id;
    private String name;
    private LocalDateTime localDateTime;
    private List<Ticket> tickets;

    public Film(String name, LocalDateTime localDateTime, List<Ticket> tickets) {
        this.name = name;
        this.localDateTime = localDateTime;
        this.tickets = tickets;
    }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", localDateTime=" + localDateTime +
                '}';
    }
}
