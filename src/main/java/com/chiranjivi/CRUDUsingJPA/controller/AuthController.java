package com.chiranjivi.CRUDUsingJPA.controller;

import com.chiranjivi.CRUDUsingJPA.dto.RegisterUser;

import com.chiranjivi.CRUDUsingJPA.model.User;
import com.chiranjivi.CRUDUsingJPA.repository.UserRepository;
import com.chiranjivi.CRUDUsingJPA.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterUser request) {
        userService.register(request);

        ApiResponse response = new ApiResponse(
                HttpStatus.CREATED.value(),
                "User registration successful",
                null
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody RegisterUser request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            ApiResponse response = new ApiResponse(
                    401,
                    "Invalid password",
                    null
            );
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        ApiResponse response = new ApiResponse(
                200,
                "Login successful",
                null
        );

        return ResponseEntity.ok(response);
    }
}
