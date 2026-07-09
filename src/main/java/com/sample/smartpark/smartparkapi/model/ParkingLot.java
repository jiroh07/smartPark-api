package com.sample.smartpark.smartparkapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ParkingLot {


    @Id
    private String lotId;

    private String location;
    private int capacity;
    private int occupancy;

    public String getLotId() {
        return lotId;
    }

    public void setLotId(String lotId) {
        this.lotId = lotId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(int occupancy) {
        this.occupancy = occupancy;
    }


}
