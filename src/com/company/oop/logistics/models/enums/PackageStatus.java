package com.company.oop.logistics.models.enums;

public enum PackageStatus {
    CREATED, // use this for packages not assigned to a route
    ASSIGNED_TO_ROUTE,
    EN_ROUTE,
    DELIVERED
}
