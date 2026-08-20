package com.ltms.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ltms.model.LogisticsRequest;
import com.ltms.model.Priority;
import com.ltms.model.RequestStatus;
import com.ltms.model.TransportMode;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/requests")
public class LogisticsRequestController {

    private final List<LogisticsRequest> requests = new ArrayList<>();

    public LogisticsRequestController() {

        LogisticsRequest request1 = new LogisticsRequest(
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

        request1.setId(1L);
        requests.add(request1);

        LogisticsRequest request2 = new LogisticsRequest(
            "LR-2026-0002",
            "Houston, TX",
            "El Paso, TX",
            "Medical Supplies",
            "Supplies",
            40,
            875.25,
            TransportMode.AIR,
            Priority.URGENT,
            RequestStatus.SCHEDULED,
            LocalDate.of(2026, 8, 26),
            LocalDate.of(2026, 8, 26)
        );

        request2.setId(2L);
        requests.add(request2);
    }

    @GetMapping
    public List<LogisticsRequest> getAllRequests() {
        return requests;
    }

    @GetMapping("/{id}")
    public LogisticsRequest getRequestById(@PathVariable Long id) {

        for (LogisticsRequest request : requests) {
            if (request.getId() != null && request.getId().equals(id)) {
                return request;
            }
        }

        return null;
    }
@PostMapping
public LogisticsRequest createRequest(@RequestBody LogisticsRequest request) {

    long nextId = requests.size() + 1L;

    request.setId(nextId);
    requests.add(request);

    return request;
}    
@PutMapping("/{id}")
public LogisticsRequest updateRequest(
        @PathVariable Long id,
        @RequestBody LogisticsRequest updatedRequest) {

    for (LogisticsRequest request : requests) {

        if (request.getId() != null && request.getId().equals(id)) {

            request.setRequestNumber(updatedRequest.getRequestNumber());
            request.setOrigin(updatedRequest.getOrigin());
            request.setDestination(updatedRequest.getDestination());
            request.setCargoDescription(updatedRequest.getCargoDescription());
            request.setCargoType(updatedRequest.getCargoType());
            request.setQuantity(updatedRequest.getQuantity());
            request.setWeight(updatedRequest.getWeight());
            request.setTransportMode(updatedRequest.getTransportMode());
            request.setPriority(updatedRequest.getPriority());
            request.setStatus(updatedRequest.getStatus());
            request.setRequestedPickupDate(updatedRequest.getRequestedPickupDate());
            request.setEstimatedDeliveryDate(updatedRequest.getEstimatedDeliveryDate());

            return request;
        }
    }

    return null;
}
@DeleteMapping("/{id}")
public void deleteRequest(@PathVariable Long id) {

    requests.removeIf(request ->
        request.getId() != null && request.getId().equals(id)
    );
}
}