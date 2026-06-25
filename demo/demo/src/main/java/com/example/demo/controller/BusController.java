package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.Ticket;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.TicketRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BusController {

    UserRepository userRepo = new UserRepository();
    TicketRepository ticketRepo = new TicketRepository();

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        userRepo.save(user);
        return "User Registered Successfully";
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    @PostMapping("/book")
    public String bookTicket(@RequestBody Ticket ticket) {
        ticketRepo.save(ticket);
        return "Ticket Booked Successfully";
    }

    @GetMapping("/tickets")
    public List<Ticket> getTickets() {
        return ticketRepo.findAll();
    }
}