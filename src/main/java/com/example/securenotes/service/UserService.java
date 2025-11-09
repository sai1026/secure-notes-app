package com.example.securenotes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.securenotes.model.User;
import com.example.securenotes.repository.UserRepository;
import com.example.securenotes.util.JwtUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(User user) {
        userRepository.save(user);
        return "User registered successfully!";
    }

    public String generateTokenForUser(User user) {
        return jwtUtil.generateToken(user.getUsername());
    }
}
