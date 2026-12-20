
package com.hexaware.model;

import java.time.LocalDateTime;

public class Shipment {

    private int shipmentId;
    private int carrierId;
    private int originHubId;
    private int destinationHubId;
    private String shipmentStatus;
    private LocalDateTime createdAt;
    private LocalDateTime estimatedDelivery;
    private LocalDateTime actualDelivery;

    public Shipment() {
    }

    public Shipment(int shipmentId, int carrierId, int originHubId,
                    int destinationHubId, String shipmentStatus,
                    LocalDateTime createdAt, LocalDateTime estimatedDelivery,
                    LocalDateTime actualDelivery) {

        this.shipmentId = shipmentId;
        this.carrierId = carrierId;
        this.originHubId = originHubId;
        this.destinationHubId = destinationHubId;
        this.shipmentStatus = shipmentStatus;
        this.createdAt = createdAt;
        this.estimatedDelivery = estimatedDelivery;
        this.actualDelivery = actualDelivery;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public int getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(int carrierId) {
        this.carrierId = carrierId;
    }

    public int getOriginHubId() {
        return originHubId;
    }

    public void setOriginHubId(int originHubId) {
        this.originHubId = originHubId;
    }

    public int getDestinationHubId() {
        return destinationHubId;
    }

    public void setDestinationHubId(int destinationHubId) {
        this.destinationHubId = destinationHubId;
    }

    public String getShipmentStatus() {
        return shipmentStatus;
    }

    public void setShipmentStatus(String shipmentStatus) {
        this.shipmentStatus = shipmentStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public LocalDateTime getActualDelivery() {
        return actualDelivery;
    }

    public void setActualDelivery(LocalDateTime actualDelivery) {
        this.actualDelivery = actualDelivery;
    }
}
