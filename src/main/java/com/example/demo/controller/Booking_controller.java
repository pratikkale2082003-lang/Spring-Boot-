package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.UserRepository.RouteRepository;
import com.example.demo.model.Booking_model;
import com.example.demo.model.route;
import com.example.demo.service.Booking_service;

@Controller
public class Booking_controller {

    @Autowired
    Booking_service sr;
    
    @Autowired
    private RouteRepository ropo;

    @GetMapping("/bookticket")
    public String showbookingForm(Model model) {
    	List<route> ro = ropo.findAll();
    	
        model.addAttribute("routes", ro); // Use correct map name
        return "bookingform";
    }

    @PostMapping("/bookticket")
    public String savedata(@ModelAttribute Booking_model m,
                           @RequestParam("rid")  int rid) {

      route r = ropo.findById(rid).orElse(null);
      
      
      if (r == null) {
    	  
    	   throw new RuntimeException("Route Not Found ");
    	   
      }
      
      m.setSource(r.getSource());
      m.setDestination(r.getDestination());
      m.setBaseFare(r.getPrice());
       
        sr.calculateAndSave(m);
        return "redirect:/showticket";
    }

    @GetMapping("/showticket")
    public String showticket(Model m) {
        List<Booking_model> list = sr.getAllticket();
        m.addAttribute("ticket", list);
        return "showticket";
    }

    @GetMapping("/delete4/{id}")
    public String deek(@PathVariable int id) {
        sr.delete(id);
        return "redirect:/showticket";
    }
}
