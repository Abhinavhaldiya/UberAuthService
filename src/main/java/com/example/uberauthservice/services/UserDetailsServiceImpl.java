package com.example.uberauthservice.services;

import com.example.uberauthservice.helpers.AuthPassengerDetail;
import com.example.uberauthservice.repositories.PassengerRepository;
import com.example.uberentityservice.models.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private PassengerRepository passengerRepository;


    @Override
    public UserDetails loadUserByUsername(String email) {
        Passenger passenger = passengerRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        return new AuthPassengerDetail(passenger.getEmail(), passenger.getPassword());
    }
}
