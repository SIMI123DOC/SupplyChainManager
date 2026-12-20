
package com.hexaware.model;

public class Carrier {

    private int carrierId;
    private String carrierName;
    private String contactNumber;
    private boolean fragileCertified;

    public Carrier() {
    }

    public Carrier(int carrierId, String carrierName,
                   String contactNumber, boolean fragileCertified) {
        this.carrierId = carrierId;
        this.carrierName = carrierName;
        this.contactNumber = contactNumber;
        this.fragileCertified = fragileCertified;
    }

    public int getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(int carrierId) {
        this.carrierId = carrierId;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public boolean isFragileCertified() {
        return fragileCertified;
    }

    public void setFragileCertified(boolean fragileCertified) {
        this.fragileCertified = fragileCertified;
    }
}
