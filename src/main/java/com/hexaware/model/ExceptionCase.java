
package com.hexaware.model;

import java.time.LocalDateTime;

public class ExceptionCase {

    private int exceptionId;
    private int shipmentId;
    private String exceptionType;
    private String description;
    private String exceptionStatus;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    public ExceptionCase() {
    }

    public ExceptionCase(int exceptionId, int shipmentId,
                         String exceptionType, String description,
                         String exceptionStatus, LocalDateTime createdAt,
                         LocalDateTime resolvedAt) {
        this.exceptionId = exceptionId;
        this.shipmentId = shipmentId;
        this.exceptionType = exceptionType;
        this.description = description;
        this.exceptionStatus = exceptionStatus;
        this.createdAt = createdAt;
        this.resolvedAt = resolvedAt;
    }

    public int getExceptionId() {
        return exceptionId;
    }

    public void setExceptionId(int exceptionId) {
        this.exceptionId = exceptionId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getExceptionType() {
        return exceptionType;
    }

    public void setExceptionType(String exceptionType) {
        this.exceptionType = exceptionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getExceptionStatus() {
        return exceptionStatus;
    }

    public void setExceptionStatus(String exceptionStatus) {
        this.exceptionStatus = exceptionStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
