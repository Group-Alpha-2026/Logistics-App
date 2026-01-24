package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.enums.City;

public interface DistanceRepository {

    int getDistance(City from, City to);
}
