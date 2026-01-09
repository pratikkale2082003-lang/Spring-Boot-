package com.example.demo.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Ticket;
import com.example.demo.model.UserModel;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    List<Ticket> findByCustomerId(Integer customerId);



    List<Ticket> findByAssignedTo(UserModel staff);

}
