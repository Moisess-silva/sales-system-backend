package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.LoginRequestDTO;
import com.ecommerce.salessystem.dto.LoginResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO data) {
        var authToken = new UsernamePasswordAuthenticationToken(
                data.getUsername(), data.getPassword()
        );

        var auth = authenticationManager.authenticate(authToken);

        String token = "fake-jwt-token"; // depois você pode melhorar isso

        return new LoginResponseDTO(token);
    }
}