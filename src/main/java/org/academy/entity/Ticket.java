package org.academy.entity;

import lombok.Data;

@Data
public class Ticket {
    private Integer id;
    private Integer personId = null;
    private String filmName;
    private Integer seatNumber;
    private Double cost;
    private boolean isBought = false;

    public Ticket(String filmName, Integer seatNumber, Double cost) {
        this.filmName = filmName;
        this.seatNumber = seatNumber;
        this.cost = cost;
    }

    public Ticket(Integer id, String filmName, Integer seatNumber, Double cost) {
        this.id = id;
        this.filmName = filmName;
        this.seatNumber = seatNumber;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                ", personId=" + personId +
                ", filmName='" + filmName + '\'' +
                ", seatNumber=" + seatNumber +
                ", cost=" + cost +
                ", isBought=" + isBought +
                '}';
    }
}
