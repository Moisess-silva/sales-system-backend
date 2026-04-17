package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.UserDTO;
import com.ecommerce.salessystem.model.User;
import com.ecommerce.salessystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(@RequestBody UserDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<User> findAll() {
        return service.findAll();
    }
}