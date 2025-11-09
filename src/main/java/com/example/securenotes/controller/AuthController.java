package com.example.securenotes.controller;
import org.springframework.http.ResponseEntity;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.securenotes.dto.AuthRequest;
import com.example.securenotes.dto.AuthResponse;
import com.example.securenotes.model.User;
import com.example.securenotes.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private com.example.securenotes.repository.UserRepository userRepository;

    @Autowired
    private com.example.securenotes.util.JwtUtil jwtUtil;


    @PostMapping("/register")
    public AuthResponse register(@RequestBody AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        String message = userService.register(user);
        String token = userService.generateTokenForUser(user);

        return new AuthResponse(message, token);
    }
        @PostMapping("/login")
        public ResponseEntity<AuthResponse> loginUser(@RequestBody AuthRequest request) {
            // Validate user credentials
            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found!"));

            if (!user.getPassword().equals(request.getPassword())) {
                throw new RuntimeException("Invalid password!");
            }

            // Generate JWT token
            String token = jwtUtil.generateToken(request.getUsername());

            return ResponseEntity.ok(new AuthResponse("Login successful!", token));
        }
            @GetMapping("/secure")
            public ResponseEntity<String> secureEndpoint() {
                return ResponseEntity.ok("Welcome, you have accessed a protected endpoint!");
            }

        }

    

