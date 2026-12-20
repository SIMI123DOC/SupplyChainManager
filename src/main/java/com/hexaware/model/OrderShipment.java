
package com.hexaware.model;

public class OrderShipment {

    private int orderId;
    private int shipmentId;

    public OrderShipment() {
    }

    public OrderShipment(int orderId, int shipmentId) {
        this.orderId = orderId;
        this.shipmentId = shipmentId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }
}
