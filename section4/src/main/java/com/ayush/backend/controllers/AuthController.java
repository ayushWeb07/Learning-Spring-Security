package com.ayush.backend.controllers;

import com.ayush.backend.models.CustomerModel;
import com.ayush.backend.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody CustomerModel customerModel) {
        try {

            String hashedPassword= this.passwordEncoder.encode(customerModel.getPassword());
            customerModel.setPassword(hashedPassword);

            CustomerModel savedCustomerModel= this.customerRepository.save(customerModel);

            if (savedCustomerModel.getId() > 0) {
                return ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body("User registration was successful");
            }

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("User registration failed!");

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(String.format("Something went wrong while user registration: %s", e.getMessage()));
        }
    }
}
