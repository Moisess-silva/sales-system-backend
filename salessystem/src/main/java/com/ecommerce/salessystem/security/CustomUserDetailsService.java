package com.ecommerce.salessystem.security;

import com.ecommerce.salessystem.model.User;
import com.ecommerce.salessystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String cpf) {

        System.out.println("LOGIN TENTADO COM CPF: " + cpf);

        User user = repository.findByCpf(cpf)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getCpf())
                .password(user.getPassword())
                .roles(user.getRole()) // NÃO colocar ROLE_
                .build();
    }
}