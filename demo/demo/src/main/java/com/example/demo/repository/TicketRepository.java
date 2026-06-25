package com.example.demo.repository;

import com.example.demo.model.Ticket;
import java.util.ArrayList;
import java.util.List;

public class TicketRepository {

    private List<Ticket> tickets = new ArrayList<>();

    public void save(Ticket ticket) {
        tickets.add(ticket);
    }

    public List<Ticket> findAll() {
        return tickets;
    }
}