package com.example.uberauthservice.DTOs;

import com.example.uberentityservice.models.Passenger;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDto {
    private String id;

    private String name;

    private String email;

    private String phoneNumber;

    private LocalDateTime createdAt;

    public static PassengerDto from(Passenger p) {
        return PassengerDto.builder()
                .id(p.getId().toString())
                .createdAt(p.getCreatedAt())
                .email(p.getEmail())
                .phoneNumber(p.getPhoneNumber())
                .name(p.getName())
                .build();
    }
}
