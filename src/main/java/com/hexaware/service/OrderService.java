package com.hexaware.service;

import com.hexaware.model.Order;
import java.sql.SQLException;
import java.util.List;

public interface OrderService {
    void addOrder(Order order) throws SQLException;
    Order getOrderById(int orderId) throws SQLException;
    List<Order> getAllOrders() throws SQLException;
}