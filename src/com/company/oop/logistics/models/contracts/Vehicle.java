package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;

public interface Vehicle extends Identifiable{

    VehicleName getName();

    int getCapacity();

    int getMaxRange();

    VehicleStatus getStatus();

    void setStatus(VehicleStatus status);

}
