package com.jwt.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jwt.dto.RegisterRequest;
import com.jwt.entity.User;
import com.jwt.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // required for dependency injection
public class UserService {

    private final UserRepository userRepository; // dependency injection for user repository
    private final PasswordEncoder passwordEncoder;// dependency injection for password encoder

    public void register(RegisterRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();
        userRepository.save(user);
    }

}
