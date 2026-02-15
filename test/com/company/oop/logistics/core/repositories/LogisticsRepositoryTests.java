package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogisticsRepositoryTests {

    LogisticsRepository logisticsRepository;

    @BeforeEach
    public void beforeEach(){logisticsRepository = new LogisticsRepositoryImpl();}

    @Test
    public void should_ThrowException_When_Id_NotFound(){


        logisticsRepository.createDeliveryPackage(City.MEL, City.ADL, 30.30, "Test");

        Assertions.assertThrows(IllegalArgumentException.class, () -> logisticsRepository.findElementById(logisticsRepository.getAllPackages(), 2));
    }

    @Test
    public void should_Create_Package_When_Params_Are_Correct(){
        logisticsRepository.createDeliveryPackage(City.MEL, City.ADL, 30.30, "Test");
        Assertions.assertEquals(1, logisticsRepository.getAllPackages().size());
    }

    @Test
    public void should_Create_Route_When_Params_Are_Correct(){

        List<RouteStop> stops = new ArrayList<>();
        stops.add(new RouteStopImpl(City.ADL, LocalDateTime.now()));
        stops.add(new RouteStopImpl(City.BRI, LocalDateTime.now()));

        logisticsRepository.createRoute(stops, LocalDateTime.now());

        Assertions.assertEquals(1, logisticsRepository.getRoutes().size());
    }

    @Test
    public void should_get_unassignedPackages_when_called(){

        List<DeliveryPackage> packagesToCheck = new ArrayList<>();

        logisticsRepository.createDeliveryPackage(City.MEL, City.ADL, 30.30, "Test1").setStatus(PackageStatus.ASSIGNED_TO_ROUTE);
        packagesToCheck.add(logisticsRepository.createDeliveryPackage(City.MEL, City.ADL, 30.30, "Test2"));


        Assertions.assertEquals(packagesToCheck.size(), logisticsRepository.getUnassignedPackages().size());
    }



}
