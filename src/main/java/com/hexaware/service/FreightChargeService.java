
package com.hexaware.service;

import com.hexaware.model.FreightCharge;
import java.sql.SQLException;
import java.util.List;

public interface FreightChargeService {

    void calculateFreightCharge(int shipmentId) throws SQLException;

    FreightCharge getFreightChargeByShipmentId(int shipmentId)
            throws SQLException;

    List<FreightCharge> getAllFreightCharges() throws SQLException;

    // Retrieve all freight charges using stored procedure
    List<FreightCharge> getAllFreightChargesUsingProcedure()
            throws SQLException;
}
