
package com.hexaware.service.impl;

import com.hexaware.dao.ExceptionCaseDAO;
import com.hexaware.dao.ShipmentDAO;
import com.hexaware.model.ExceptionCase;
import com.hexaware.model.Shipment;
import com.hexaware.service.ExceptionService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class ExceptionServiceImpl implements ExceptionService {

    private final ExceptionCaseDAO exceptionCaseDAO =
            new ExceptionCaseDAO();

    private final ShipmentDAO shipmentDAO =
            new ShipmentDAO();

    @Override
    public void addException(ExceptionCase exceptionCase)
            throws SQLException {

        exceptionCaseDAO.addException(exceptionCase);
    }

    @Override
    public void resolveException(int exceptionId)
            throws SQLException {

        exceptionCaseDAO.resolveException(exceptionId);
    }

    @Override
    public List<ExceptionCase> getAllExceptions()
            throws SQLException {

        return exceptionCaseDAO.getAllExceptions();
    }

    @Override
    public void checkDelayedShipments()
            throws SQLException {

        List<Shipment> shipments =
                shipmentDAO.getAllShipments();

        List<ExceptionCase> exceptions =
                exceptionCaseDAO.getAllExceptions();

        LocalDateTime now = LocalDateTime.now();

        for (Shipment shipment : shipments) {

            if ("Delivered".equals(shipment.getShipmentStatus())) {
                continue;
            }

            if (now.isAfter(
                    shipment.getEstimatedDelivery().plusHours(24))) {

                boolean alreadyExists = false;

                for (ExceptionCase exception : exceptions) {

                    if (exception.getShipmentId()
                            == shipment.getShipmentId()
                            && "DELAY".equals(exception.getExceptionType())
                            && "OPEN".equals(exception.getExceptionStatus())) {

                        alreadyExists = true;
                        break;
                    }
                }

                if (!alreadyExists) {

                    ExceptionCase exceptionCase =
                            new ExceptionCase();

                    exceptionCase.setShipmentId(
                            shipment.getShipmentId());

                    exceptionCase.setExceptionType("DELAY");

                    exceptionCase.setDescription(
                            "Shipment delayed more than 24 hours " +
                                    "past estimated delivery.");

                    exceptionCase.setExceptionStatus("OPEN");

                    exceptionCaseDAO.addException(exceptionCase);
                }
            }
        }

        System.out.println(
                "Delayed shipment check completed successfully!");
    }
}
