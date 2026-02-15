package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.Vehicle;
import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;

public abstract class AbstractVehicle implements Vehicle {

    private final int id;
    private final VehicleName name;
    private final int capacity;
    private final int maxRange;
    private VehicleStatus status;

    public AbstractVehicle(int id, VehicleName name, int capacity, int maxRange) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.maxRange = maxRange;
        this.status = VehicleStatus.FREE;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public VehicleName getName() {
        return name;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public int getMaxRange() {
        return maxRange;
    }

    @Override
    public VehicleStatus getStatus() {
        return status;
    }

    @Override
    public void setStatus(VehicleStatus status) {
        if (this.status.equals(status)) {
            throw new IllegalArgumentException(String.format("The vehicle status is already %s.", getStatus()));
        }

        this.status = status;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder(String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: ",
                getId(), getName(), getCapacity(), getMaxRange()));
        if (getStatus().equals(VehicleStatus.FREE)) {
            result.append("free");
        } else if (getStatus().equals(VehicleStatus.ASSIGNED_TO_ROUTE)){
            result.append("assigned to route");
        } else {
            result.append("en route");
        }

        return result.toString();
    }
}