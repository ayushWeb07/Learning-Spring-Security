package com.ayush.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountsController {
    @GetMapping
    public ResponseEntity<String> getAccounts() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Fetching all the accounts...");
    }
}
