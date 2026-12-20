
package com.hexaware.service;

import com.hexaware.model.ScanEvent;
import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.InvalidScanSequenceException;
import com.hexaware.exception.DeliveredShipmentModificationException;

import java.sql.SQLException;
import java.util.List;

public interface ScanEventService {

    void recordScan(ScanEvent scanEvent)
            throws SQLException,
            RecordNotFoundException,
            InvalidScanSequenceException,
            DeliveredShipmentModificationException;

    List<ScanEvent> getScanEventsByShipmentId(int shipmentId)
            throws SQLException;
}
