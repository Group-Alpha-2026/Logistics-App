package com.company.oop.logistics.commands;

public class CommandsConstants {

    // --- Success Messages ---
    public static final String PACKAGE_CREATED_MESSAGE = "Package with ID %d was created.";
    public static final String ROUTE_CREATED_MESSAGE = "Route with ID %d was created. Total distance: %d km.";
    public static final String ASSIGNED_PACKAGE = "Package ID %d assigned. Arrival at %s: %s";
    public static final String ASSIGNED_TRUCK_TO_ROUTE = """
            The truck with ID %d has been assigned to route with ID %d.
            Truck max range: %dkm
            Route total distance: %dkm""";

    // --- System & Parsing Errors ---
    public static final String INVALID_COMMAND_ERROR = "Invalid command with name: %s";
    public static final String INVALID_ENUM_FIELD_MESSAGE = "Invalid value for %s. Should be one of the existing locations.";

    // --- Truck & Vehicle Constraints ---
    public static final String TRUCK_DOES_NOT_EXIST = "The truck with ID %d does not exist.";
    public static final String TRUCK_UNAVAILABLE = "The desired truck with ID %d is not available.";
    public static final String TRUCK_RANGE_TOO_SHORT = "The truck's range of %dkm is too short for the distance of %dkm for this route";
    public static final String TRUCK_NOT_ASSIGNED = "The route with ID %d does not have an assigned truck.";
    public static final String ROUTE_HAS_ALREADY_ASSIGNED_TRUCK = "The route with ID %d has already an assigned truck with ID %d.";

    // --- Package Constraints ---
    public static final String PACKAGE_DOES_NOT_EXIST = "The package with ID %d does not exist.\n";
    public static final String PACKAGE_ASSIGNED_OR_DELIVERED = "Package %d is already assigned or delivered!";
    public static final String MAX_CAPACITY_EXCEEDED = "The package with ID %d and weight %.2f kg exceed the maximum capacity of the truck with ID %d.";

    // --- Route & Geography Constraints ---
    public static final String NO_ROUTE_WITH_ID_EXISTS = "Route with ID %d was not found";
    public static final String NO_ROUTE_FOUND = "No routes found for the desired start location %s and destination %s.";
    public static final String IDENTICAL_START_LOCATION_AND_DESTINATION = "Start location %s cannot be the same as the destination %s.";
    public static final String DESTINATION_ROUTE_MISMATCH = "Package %d destination %s is not a stop on Route %d.";
    public static final String ROUTE_DOES_NOT_COVER_REQUIRED_DESTINATIONS = "Route ID %s does not pass through the required destinations for package ID %s.";
    public static final String WRONG_DESTINATIONS_ORDER_FOR_PACKAGE = "Route ID %s does not pass through the required destinations in the correct order for package ID %s.";

    // --- Listing & State Messages ---
    public static final String NO_ROUTES_CREATED = "No routes have been created.";
    public static final String NO_PACKAGES_CREATED = "No delivery packages have been created.";
    public static final String NO_UNASSIGNEDPACKAGES = "There are currently no unassigned packages.";
}
