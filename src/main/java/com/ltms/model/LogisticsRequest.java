package com.ltms.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class LogisticsRequest {

    private Long id;
    private String requestNumber;

    private String origin;
    private String destination;

    private String cargoDescription;
    private String cargoType;
    private Integer quantity;
    private Double weight;

    private TransportMode transportMode;
    private Priority priority;
    private RequestStatus status;

    private LocalDate requestedPickupDate;
    private LocalDate estimatedDeliveryDate;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public LogisticsRequest() {
}
public LogisticsRequest(
        String requestNumber,
        String origin,
        String destination,
        String cargoDescription,
        String cargoType,
        Integer quantity,
        Double weight,
        TransportMode transportMode,
        Priority priority,
        RequestStatus status,
        LocalDate requestedPickupDate,
        LocalDate estimatedDeliveryDate) {

    this.requestNumber = requestNumber;
    this.origin = origin;
    this.destination = destination;
    this.cargoDescription = cargoDescription;
    this.cargoType = cargoType;
    this.quantity = quantity;
    this.weight = weight;
    this.transportMode = transportMode;
    this.priority = priority;
    this.status = status;
    this.requestedPickupDate = requestedPickupDate;
    this.estimatedDeliveryDate = estimatedDeliveryDate;
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
}
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getRequestNumber() {
    return requestNumber;
}

public void setRequestNumber(String requestNumber) {
    this.requestNumber = requestNumber;
}

public String getOrigin() {
    return origin;
}

public void setOrigin(String origin) {
    this.origin = origin;
}

public String getDestination() {
    return destination;
}

public void setDestination(String destination) {
    this.destination = destination;
}

public String getCargoDescription() {
    return cargoDescription;
}

public void setCargoDescription(String cargoDescription) {
    this.cargoDescription = cargoDescription;
}

public String getCargoType() {
    return cargoType;
}

public void setCargoType(String cargoType) {
    this.cargoType = cargoType;
}

public Integer getQuantity() {
    return quantity;
}

public void setQuantity(Integer quantity) {
    this.quantity = quantity;
}

public Double getWeight() {
    return weight;
}

public void setWeight(Double weight) {
    this.weight = weight;
}

public TransportMode getTransportMode() {
    return transportMode;
}

public void setTransportMode(TransportMode transportMode) {
    this.transportMode = transportMode;
}

public Priority getPriority() {
    return priority;
}

public void setPriority(Priority priority) {
    this.priority = priority;
}

public RequestStatus getStatus() {
    return status;
}

public void setStatus(RequestStatus status) {
    this.status = status;
}

public LocalDate getRequestedPickupDate() {
    return requestedPickupDate;
}

public void setRequestedPickupDate(LocalDate requestedPickupDate) {
    this.requestedPickupDate = requestedPickupDate;
}

public LocalDate getEstimatedDeliveryDate() {
    return estimatedDeliveryDate;
}

public void setEstimatedDeliveryDate(LocalDate estimatedDeliveryDate) {
    this.estimatedDeliveryDate = estimatedDeliveryDate;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}

public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
}
}