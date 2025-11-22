package com.example.hcl.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class KeepAliveTask {
    @Scheduled(fixedRate = 10000)
    public void keepAlive() {
        System.out.println("Application is alive...");
    }
}
