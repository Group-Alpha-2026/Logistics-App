package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;

public class ActrosTruck extends AbstractVehicle {

    public static final int ACTROS_CAPACITY_KG = 26000;
    public static final int ACTROS_MAX_RANGE_KM = 13000;


    public ActrosTruck(int id) {
        super(id, VehicleName.ACTROS, ACTROS_CAPACITY_KG, ACTROS_MAX_RANGE_KM);
    }
}
