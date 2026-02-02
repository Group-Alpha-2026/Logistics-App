package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.PackageImpl;
import com.company.oop.logistics.models.enums.City;

import java.util.List;

public interface DeliveryHub {

    City getLocationName();

    List<PackageImpl> getPackages();

    String addPackage(PackageImpl p);

    String removePackage(PackageImpl p);

    double getUnassignedPackagesWeight();
}
