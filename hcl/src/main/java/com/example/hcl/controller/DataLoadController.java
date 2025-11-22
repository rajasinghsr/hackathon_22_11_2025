package com.example.hcl.controller;

import com.example.hcl.service.AuditSummaryResponse;
import com.example.hcl.service.DataAggregator;
import com.example.hcl.service.DataLoadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class DataLoadController {

    @Autowired
    private DataLoadService dataLoadService;
    @Autowired
    private DataAggregator dataAggregator;

    @GetMapping("/audit")
    public AuditSummaryResponse getAuditRecords(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

        return dataLoadService.getAllData(startDate, endDate);
    }
}
