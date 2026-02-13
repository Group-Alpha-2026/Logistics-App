package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;

public class ManTruck extends AbstractVehicle {

    public static final int MAN_CAPACITY_KG = 37000;
    public static final int MAN_MAX_RANGE_KM = 10000;

    public ManTruck(int id) {
        super(id, VehicleName.MAN, MAN_CAPACITY_KG, MAN_MAX_RANGE_KM);
    }
}
