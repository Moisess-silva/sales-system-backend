package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.UserDTO;
import com.ecommerce.salessystem.model.User;
import com.ecommerce.salessystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public User create(UserDTO dto) {
        User user = new User();

        user.setName(dto.getName());
        user.setCpf(dto.getCpf());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        return repository.save(user);
    }

    public List<User> findAll() {
        return repository.findAll();
    }
}