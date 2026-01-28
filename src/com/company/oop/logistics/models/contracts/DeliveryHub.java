package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.PackageImpl;
import com.company.oop.logistics.models.enums.LocationName;

import java.util.List;

public interface DeliveryHub {

    LocationName getLocationName();

    List<PackageImpl> getPackages();

    String addPackage(PackageImpl p);

    String removePackage(PackageImpl p);

    double getUnassignedPackagesWeight();
}
