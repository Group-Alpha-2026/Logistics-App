package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;

public class ScaniaTruck extends AbstractVehicle {

    public static final int SCANIA_CAPACITY_KG = 42000;
    public static final int SCANIA_MAX_RANGE_KM = 8000;

    public ScaniaTruck(int id) {
        super(id, VehicleName.SCANIA, SCANIA_CAPACITY_KG, SCANIA_MAX_RANGE_KM);
    }
}
