package com.yamama.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yamama.entities.User;
import com.yamama.repos.UserRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new RuntimeException("Email already exists");
        }
        return userRepository.save(user);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            User foundUser = userRepository.findByEmailAndPassword(
                user.getEmail(), 
                user.getPassword()
            );

            if (foundUser == null) {
                // Identifiants invalides → 401 Unauthorized
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                     .body("Invalid credentials");
            }

            // OK → renvoie seulement id et email pour éviter de renvoyer le password
            Map<String, Object> response = new HashMap<>();
            response.put("id", foundUser.getId());
            response.put("email", foundUser.getEmail());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Pour tout autre problème → 500 avec message
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Server error: " + e.getMessage());
        }
    }

}
