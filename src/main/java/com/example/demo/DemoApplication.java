package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "*") 
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Variable to store money
    int balance = 5000;

    @GetMapping("/balance")
    public int getBalance() {
        return balance;
    }

    @PostMapping("/deposit")
    public int deposit(@RequestParam int amount) {
        balance = balance + amount;
        return balance;
    }

    @PostMapping("/withdraw")
    public int withdraw(@RequestParam int amount) {
        if (balance >= amount) {
            balance = balance - amount;
        }
        return balance;
    }
}