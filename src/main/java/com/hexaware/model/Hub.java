
package com.hexaware.model;

public class Hub {

    private int hubId;
    private String hubName;
    private String location;

    public Hub() {
    }

    public Hub(int hubId, String hubName, String location) {
        this.hubId = hubId;
        this.hubName = hubName;
        this.location = location;
    }

    public int getHubId() {
        return hubId;
    }

    public void setHubId(int hubId) {
        this.hubId = hubId;
    }

    public String getHubName() {
        return hubName;
    }

    public void setHubName(String hubName) {
        this.hubName = hubName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
