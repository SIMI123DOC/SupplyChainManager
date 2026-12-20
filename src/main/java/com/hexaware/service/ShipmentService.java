package com.hexaware.service;
import java.sql.SQLException;
import java.util.List;
import com.hexaware.model.Shipment;
import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.FragileCarrierException;

import java.sql.SQLException;
import java.util.List;

public interface ShipmentService {

    void createShipment(Shipment shipment, List<Integer> orderIds)
            throws SQLException, RecordNotFoundException, FragileCarrierException;

    Shipment getShipmentById(int shipmentId) throws SQLException;

    List<Shipment> getAllShipments() throws SQLException;
    List<Shipment> getAllShipmentsUsingProcedure() throws SQLException;
}