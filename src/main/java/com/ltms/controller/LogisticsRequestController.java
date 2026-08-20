package com.ltms.controller;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ltms.model.LogisticsRequest;
import com.ltms.model.Priority;
import com.ltms.model.RequestStatus;
import com.ltms.model.TransportMode;

@RestController
@RequestMapping("/api/requests")
public class LogisticsRequestController {

    @GetMapping("/sample")
    public LogisticsRequest getSampleRequest() {

        return new LogisticsRequest(
            "LR-2026-0001",
            "San Antonio, TX",
            "Dallas, TX",
            "Communications Equipment",
            "Equipment",
            12,
            2400.50,
            TransportMode.GROUND,
            Priority.HIGH,
            RequestStatus.PENDING,
            LocalDate.of(2026, 8, 25),
            LocalDate.of(2026, 8, 27)
        );
    }
}