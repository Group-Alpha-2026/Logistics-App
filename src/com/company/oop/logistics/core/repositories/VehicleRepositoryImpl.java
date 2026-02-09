package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class VehicleRepositoryImpl implements VehicleRepository {

    private Map<Integer, VehicleImpl> vehicleMap; //TODO explain

    public VehicleRepositoryImpl(){
        this.vehicleMap = new HashMap<>();
        loadVehicles();
    }

    @Override
    public void assignVehicle(VehicleImpl vehicle) {
       vehicle.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);
    }

    @Override
    public void unAssignVehicle(VehicleImpl vehicle) {
       vehicle.setStatus(VehicleStatus.FREE);
    }

    @Override
    public VehicleImpl getVehicle(VehicleImpl vehicle) {
        return vehicleMap.get(vehicle.getId());
    }
    @Override
    public  Map<Integer, VehicleImpl> getAllVehicle() {
        return vehicleMap;
    }

    @Override
    public Map<Integer, VehicleImpl> getAllAssignedVehicles() {
        return vehicleMap.entrySet().stream().filter(x -> x.getValue().getStatus().equals(VehicleStatus.ASSIGNED_TO_ROUTE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<Integer, VehicleImpl> getAllUnAssignedVehicles() {
        return vehicleMap.entrySet().stream().filter(x -> x.getValue().getStatus().equals(VehicleStatus.FREE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public void loadVehicles() {

        for (int i = 1001; i <= 1010 ; i++) {
            vehicleMap.put(i, new VehicleImpl(i, VehicleName.SCANIA, 42000, 8000));
        }
        for (int i = 1011; i <= 1025; i++) {

            vehicleMap.put(i, new VehicleImpl(i, VehicleName.MAN, 37000, 10000));
        }
        for (int i = 1026; i <= 1040 ; i++) {

            vehicleMap.put(i, new VehicleImpl(i, VehicleName.ACTROS, 26000, 13000));
        }

    }
}
