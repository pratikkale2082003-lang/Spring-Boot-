package com.example.demo.controller;

import com.example.demo.model.Ticket;
import com.example.demo.model.UserModel;
import com.example.demo.service.TicketService;
import com.example.demo.service.UserServices;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private UserServices usersr;

    @Autowired
    private TicketService ticketService;

    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session, Model model){
        UserModel user = (UserModel) session.getAttribute("user");

        if(user == null || user.getRole() != UserModel.Role.admin){
            model.addAttribute("error","Unauthorized");
            return "logincheck";
        }

        List<Ticket> tickets = ticketService.getAllTicket();
        model.addAttribute("tickets", tickets);
        model.addAttribute("user", user);

        return "admin-dashboard";
    }


    // OPEN STAFF DASHBOARD WITH TICKET DATA
    @GetMapping("/assignTicket")
    public String assignTicketPage(@RequestParam("ticketId") Integer ticketId,
                                   Model model,
                                   HttpSession session) {

        Ticket ticket = ticketService.getById(ticketId);
        List<UserModel> staffList = usersr.getStaffUsers();

        model.addAttribute("ticket", ticket);
        model.addAttribute("staffList", staffList);
        model.addAttribute("user", session.getAttribute("user"));

        return "staff-dashboard";   // No redirect → direct page load with ticket
    }



    @PostMapping("/assignTicket")
    public String assignTicket(@RequestParam("ticketId") Integer ticketId,
                               @RequestParam("staffId") Integer staffId) {

        Ticket ticket = ticketService.getById(ticketId);
        UserModel staff = usersr.getUserById(staffId);

        if (ticket != null && staff != null) {
            ticket.setAssignedTo(staff);
            ticket.setStatus("Assigned");
            ticketService.saveTicket(ticket);
        }

        return "redirect:/admin-dashboard";
    }
}
