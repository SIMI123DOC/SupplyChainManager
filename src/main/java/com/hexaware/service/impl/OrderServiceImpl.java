
package com.hexaware.service.impl;

import com.hexaware.dao.OrderDAO;
import com.hexaware.model.Order;
import com.hexaware.service.OrderService;

import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    private final OrderDAO orderDAO = new OrderDAO();

    @Override
    public void addOrder(Order order) throws SQLException {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null!");
        }

        if (order.getCustomerId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID!");
        }

        if (order.getWeight() <= 0) {
            throw new IllegalArgumentException(
                    "Order weight must be greater than zero!");
        }

        if (order.getOrderDate() == null) {
            throw new IllegalArgumentException(
                    "Order date is required!");
        }

        orderDAO.addOrder(order);

        System.out.println("Order added successfully!");
    }

    @Override
    public Order getOrderById(int orderId)
            throws SQLException {

        if (orderId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid order ID!");
        }

        return orderDAO.getOrderById(orderId);
    }

    @Override
    public List<Order> getAllOrders()
            throws SQLException {

        return orderDAO.getAllOrders();
    }
}
