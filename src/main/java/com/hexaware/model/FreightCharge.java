

package com.hexaware.model;

import java.time.LocalDateTime;

public class FreightCharge {

    private int chargeId;
    private int shipmentId;
    private double totalWeight;
    private double chargeAmount;
    private LocalDateTime calculatedAt;

    public FreightCharge() {
    }

    public FreightCharge(int chargeId, int shipmentId,
                         double totalWeight, double chargeAmount,
                         LocalDateTime calculatedAt) {
        this.chargeId = chargeId;
        this.shipmentId = shipmentId;
        this.totalWeight = totalWeight;
        this.chargeAmount = chargeAmount;
        this.calculatedAt = calculatedAt;
    }

    public int getChargeId() {
        return chargeId;
    }

    public void setChargeId(int chargeId) {
        this.chargeId = chargeId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(double totalWeight) {
        this.totalWeight = totalWeight;
    }

    public double getChargeAmount() {
        return chargeAmount;
    }

    public void setChargeAmount(double chargeAmount) {
        this.chargeAmount = chargeAmount;
    }

    public LocalDateTime getCalculatedAt() {
        return calculatedAt;
    }

    public void setCalculatedAt(LocalDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
    }
}

