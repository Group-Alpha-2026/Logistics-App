package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.LocationName;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.util.ArrayList;
import java.util.List;

public class DeliveryHubImpl implements com.company.oop.logistics.models.contracts.DeliveryHub {
    private final LocationName locationName;
    private final List<PackageImpl> packages;

    public DeliveryHubImpl(LocationName locationName, List<PackageImpl> packages) {
        this.locationName = locationName;
        this.packages = new ArrayList<>();
    }

    @Override
    public LocationName getLocationName() {
        return locationName;
    }

    @Override
    public List<PackageImpl> getPackages() {
        return packages;
    }

    @Override
    public String addPackage(PackageImpl p) {
        packages.add(p);
        return String.format("Package with ID %s was successfully added to the %s hub.", p.getId(), locationName);

    }

    @Override
    public String removePackage(PackageImpl p) {
        packages.remove(p);
        return String.format("Package with ID %s has left the %s hub", p.getId(), locationName);
    }

    @Override
    public double getUnassignedPackagesWeight() {
        double totalUnassignedWeight = 0;
        for (PackageImpl p:packages) {
            if (!p.getStatus().equals(PackageStatus.CREATED)) {
                totalUnassignedWeight += p.getWeight();
            }
        }

        return totalUnassignedWeight;
    }
}
