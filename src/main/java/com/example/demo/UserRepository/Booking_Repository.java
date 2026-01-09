package com.example.demo.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Booking_model;

public  interface  Booking_Repository  extends JpaRepository<Booking_model, Integer>{

}
