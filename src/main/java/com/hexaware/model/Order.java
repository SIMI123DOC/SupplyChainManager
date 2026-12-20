
package com.hexaware.model;

import java.time.LocalDate;

public class Order {

    private int orderId;
    private int customerId;
    private LocalDate orderDate;
    private double weight;
    private boolean fragile;

    public Order() {
    }

    public Order(int orderId, int customerId, LocalDate orderDate,
                 double weight, boolean fragile) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.weight = weight;
        this.fragile = fragile;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isFragile() {
        return fragile;
    }

    public void setFragile(boolean fragile) {
        this.fragile = fragile;
    }
}
