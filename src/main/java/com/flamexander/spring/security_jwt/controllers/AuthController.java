package com.flamexander.spring.security_jwt.controllers;


import com.flamexander.spring.security_jwt.dtos.JwtRequest;
import com.flamexander.spring.security_jwt.dtos.RegistrationUserDto;
import com.flamexander.spring.security_jwt.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    @PostMapping("/auth")
    public ResponseEntity<?> createAuthToken(@RequestBody JwtRequest authRequest){
        return authService.createAuthToken1(authRequest);
    }

    @PostMapping("/registration")
    public ResponseEntity<?> createUSer(@RequestBody RegistrationUserDto registrationUserDto){
        return authService.createUSer1(registrationUserDto);
    }

}
