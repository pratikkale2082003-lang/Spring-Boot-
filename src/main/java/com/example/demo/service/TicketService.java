package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.UserRepository.TicketRepository;
import com.example.demo.model.Ticket;
import com.example.demo.model.UserModel;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketrepo;

    public Ticket createTicket(Ticket t) {
        t.setStatus("OPEN");
        t.setCreatedAt(LocalDateTime.now());
        return ticketrepo.save(t);
    }

    public List<Ticket> getTicketsByCustomer(int customerId) {
        return ticketrepo.findByCustomerId(customerId);
    }

    public List<Ticket> getAllTicket() {
        return ticketrepo.findAll();
    }

    public Ticket getById(Integer id) {
        return ticketrepo.findById(id).orElse(null);
    }

    // Fetch tickets assigned to a staff
    public List<Ticket> getTicketsAssignedTo(UserModel staff) {
        return ticketrepo.findByAssignedTo(staff);
    }

    public Ticket saveTicket(Ticket t){
        return ticketrepo.save(t);
    }
}
