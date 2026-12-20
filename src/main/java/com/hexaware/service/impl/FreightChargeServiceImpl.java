package com.hexaware.service.impl;

import com.hexaware.dao.FreightChargeDAO;
import com.hexaware.dao.OrderShipmentDAO;
import com.hexaware.dao.OrderDAO;
import com.hexaware.dao.ShipmentDAO;

import com.hexaware.model.FreightCharge;
import com.hexaware.model.Order;
import com.hexaware.model.OrderShipment;
import com.hexaware.model.Shipment;

import com.hexaware.service.FreightChargeService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class FreightChargeServiceImpl implements FreightChargeService {

    private final FreightChargeDAO freightChargeDAO = new FreightChargeDAO();
    private final OrderShipmentDAO orderShipmentDAO = new OrderShipmentDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final ShipmentDAO shipmentDAO = new ShipmentDAO();

    @Override
    public void calculateFreightCharge(int shipmentId) throws SQLException {

        // Check whether shipment exists
        Shipment shipment = shipmentDAO.getShipmentById(shipmentId);

        if (shipment == null) {
            throw new SQLException("Shipment not found!");
        }

        // Prevent duplicate freight calculation
        if (freightChargeDAO.getFreightChargeByShipmentId(shipmentId) != null) {
            throw new SQLException("Freight charge already calculated!");
        }

        // Get orders linked to shipment
        List<OrderShipment> orderShipments =
                orderShipmentDAO.getOrdersByShipmentId(shipmentId);

        if (orderShipments.isEmpty()) {
            throw new SQLException("No orders linked to this shipment!");
        }

        // Calculate total weight
        double totalWeight = 0;

        for (OrderShipment orderShipment : orderShipments) {

            Order order = orderDAO.getOrderById(orderShipment.getOrderId());

            if (order == null) {
                throw new SQLException("Order not found!");
            }

            totalWeight += order.getWeight();
        }

        // Calculate freight charge using weight slabs
        double chargeAmount;

        if (totalWeight <= 5) {
            chargeAmount = 100;
        } else if (totalWeight <= 10) {
            chargeAmount = 180;
        } else if (totalWeight <= 20) {
            chargeAmount = 300;
        } else {
            chargeAmount = 300 + Math.ceil(totalWeight - 20) * 20;
        }

        // Create and save freight charge
        FreightCharge charge = new FreightCharge(
                0,
                shipmentId,
                totalWeight,
                chargeAmount,
                LocalDateTime.now()
        );

        freightChargeDAO.addFreightCharge(charge);

        System.out.println("Freight charge calculated successfully!");
        System.out.println("Total Weight: " + totalWeight + " kg");
        System.out.println("Freight Amount: Rs. " + chargeAmount);
    }

    @Override
    public FreightCharge getFreightChargeByShipmentId(int shipmentId)
            throws SQLException {

        return freightChargeDAO.getFreightChargeByShipmentId(shipmentId);
    }

    @Override
    public List<FreightCharge> getAllFreightCharges() throws SQLException {

        return freightChargeDAO.getAllFreightCharges();
    }

    @Override
    public List<FreightCharge> getAllFreightChargesUsingProcedure()
            throws SQLException {

        return freightChargeDAO.getAllFreightChargesUsingProcedure();
    }
}