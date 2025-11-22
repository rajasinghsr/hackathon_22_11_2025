package com.example.hcl.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class KeepAliveRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application is running. Press Ctrl+C to exit.");
        Thread.currentThread().join(); // Keeps the application running
    }
}
