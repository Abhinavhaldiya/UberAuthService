package com.example.uberauthservice.services;


import com.example.uberauthservice.DTOs.PassengerSignupRequestDto;
import com.example.uberauthservice.DTOs.PassengerDto;
import com.example.uberauthservice.repositories.PassengerRepository;
import com.example.uberentityservice.models.Passenger;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private PassengerRepository passengerRepository;
    private final PasswordEncoder passwordEncoder;
    AuthService(PassengerRepository passengerRepository, PasswordEncoder passwordEncoder) {
        this.passengerRepository = passengerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public PassengerDto signup(PassengerSignupRequestDto passengerSignupRequestDto) {
        Passenger passenger = Passenger.builder().
                name(passengerSignupRequestDto.getName()).
                email(passengerSignupRequestDto.getEmail()).
                password(passwordEncoder.encode(passengerSignupRequestDto.getPassword())).
                phoneNumber(passengerSignupRequestDto.getPhoneNumber()).
                build();

        Passenger newPassenger = passengerRepository.save(passenger);

        return PassengerDto.from(newPassenger);
    }
}
