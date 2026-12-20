
package com.hexaware.model;

import java.time.LocalDateTime;

public class ScanEvent {

    private int scanId;
    private int shipmentId;
    private int hubId;
    private String scanStatus;
    private LocalDateTime scanTime;
    private String remarks;

    public ScanEvent() {
    }

    public ScanEvent(int scanId, int shipmentId, int hubId,
                     String scanStatus, LocalDateTime scanTime,
                     String remarks) {
        this.scanId = scanId;
        this.shipmentId = shipmentId;
        this.hubId = hubId;
        this.scanStatus = scanStatus;
        this.scanTime = scanTime;
        this.remarks = remarks;
    }

    public int getScanId() {
        return scanId;
    }

    public void setScanId(int scanId) {
        this.scanId = scanId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public int getHubId() {
        return hubId;
    }

    public void setHubId(int hubId) {
        this.hubId = hubId;
    }

    public String getScanStatus() {
        return scanStatus;
    }

    public void setScanStatus(String scanStatus) {
        this.scanStatus = scanStatus;
    }

    public LocalDateTime getScanTime() {
        return scanTime;
    }

    public void setScanTime(LocalDateTime scanTime) {
        this.scanTime = scanTime;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
