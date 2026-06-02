package com.example.uberauthservice.controllers;

import com.example.uberauthservice.DTOs.AuthResponseDto;
import com.example.uberauthservice.DTOs.PassengerDto;
import com.example.uberauthservice.DTOs.AuthRequestDto;
import com.example.uberauthservice.DTOs.PassengerSignupRequestDto;
import com.example.uberauthservice.services.AuthService;
import com.example.uberauthservice.services.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {

    @Value("${cookie.expiry}")
    private int cookieExipry;

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/signup/passenger")
    public ResponseEntity<PassengerDto> signUp(@RequestBody PassengerSignupRequestDto passengerRequestBodyDto) {
        PassengerDto passengerDto = authService.signup(passengerRequestBodyDto);
        return ResponseEntity.ok(passengerDto);
    }

    @PostMapping("/signin/passenger")
    public ResponseEntity<?> signIn(@RequestBody AuthRequestDto authRequestDto ) {
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequestDto.getEmail(), authRequestDto.getPassword()));
        if(authentication.isAuthenticated()) {
            String jwtToken=jwtService.generateToken(authRequestDto.getEmail());

            ResponseCookie cookie=ResponseCookie.from("jwt", jwtToken)
                    .httpOnly(true)
                    .secure(false)
                    .path("/")
                    .maxAge(cookieExipry)
                    .build();

            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(AuthResponseDto.builder().success(true).build());
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validate() {
        Object token = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(token);
    }
}
