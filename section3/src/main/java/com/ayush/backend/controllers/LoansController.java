package com.ayush.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
public class LoansController {

    @GetMapping
    public ResponseEntity<String> getLoans() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Fetching all the loans...");
    }
}
