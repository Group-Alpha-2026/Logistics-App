# Logistics App

A Java-based logistics console application for managing delivery routes, packages, transport vehicles and scheduled stops in major Australian cities.

## Table of Contents
<!-- TOC -->
* [Logistics App](#logistics-app)
  * [Table of Contents](#table-of-contents)
  * [Features](#features)
  * [Usage](#usage)
    * [Running the application](#running-the-application)
    * [Creating a delivery package](#creating-a-delivery-package)
    * [Creating a delivery route](#creating-a-delivery-route)
    * [Searching for a route based on package start location and destination](#searching-for-a-route-based-on-package-start-location-and-destination)
    * [Searching for a delivery package based on ID](#searching-for-a-delivery-package-based-on-id)
    * [Updating a delivery route by assigning a free truck to it](#updating-a-delivery-route-by-assigning-a-free-truck-to-it)
    * [Updating a delivery route by assigning a package to it](#updating-a-delivery-route-by-assigning-a-package-to-it)
    * [Viewing information about all delivery packages](#viewing-information-about-all-delivery-packages)
    * [Viewing information about all trucks](#viewing-information-about-all-trucks)
    * [Viewing information about all delivery routes](#viewing-information-about-all-delivery-routes)
  * [Technical Highlights](#technical-highlights)
    * [Route Calculation](#route-calculation)
    * [Distance Repository](#distance-repository)
    * [Logistics Repository](#logistics-repository)
  * [File Structure](#file-structure)
  * [Authors](#authors)
<!-- TOC --> 

## Features

- Create and manage delivery packages
- Create, calculate and manage delivery routes
- Manage transport vehicles
- Assign packages and trucks to delivery routes
- Search for routes and packages
- View information about delivery, routes, packages and trucks

## Usage

### Running the application

The application entry point is com.company.oop.logistics.StartUp. When you run StartUp.main(), the app will start in the console and accept commands.

The application accepts the following commands:

### Creating a delivery package

To create a delivery package, use the command "CREATEDELIVERYPACKAGE" followed by:
- start location (where the package is created) 3-letter abbreviation
- destination 3-letter abbreviation
- weight in kg
- phone number for contact with the customer

```text
//input

CREATEDELIVERYPACKAGE BRI ADL 23.45 0888564738
```

If the creation is successful, the console will print out a confirmation message.

```text
//example output 

Package with ID 3 was created.
```
If some of the provided information is invalid or incorrect, the system will print out an informative message.

```text
//example output

Invalid value for starting location. Should be one of the existing locations.
```

### Creating a delivery route

To create a delivery route, use the command "CREATEDELIVERYROUTE" followed by:

- start location (3-letter abbreviation)
- departure time (format: dd-MM-yyyyTHH:mm)
- list of stops (at least one destination city)

The system utilizes the RouteCalculator to automatically determine arrival times for subsequent stops based on distance.

```text
//input

CREATEDELIVERYROUTE SYD 15-02-2026T08:00 MEL ADL
```

If successful, the system creates the route and calculates the total distance.

```text
//example output

Route with ID 1 was created. Total distance: 1602 km.
```

### Searching for a route based on package start location and destination
To find a suitable route for a package, use the command "SEARCHROUTE" followed by the start location and the destination.
```text
//input

SEARCHROUTE SYD MEL
```
The system will list all existing routes that travel from the start location to the destination (ensuring the stop order is correct).

```text
//example output

Route 1
Stops: SYD (2026-02-15T08:00) -> MEL (2026-02-15T18:05) -> ADL (2026-02-16T02:25)
Total distance: 1602
Departure time: 2026-02-15T08:00
Expected current stop: SYD (2026-02-15T08:00)
Delivery weight: 0.000
```

If no route matches the criteria, the system will inform the user.

```text
//example output

No routes found for the desired start location SYD and destination PER.
```
### Searching for a delivery package based on ID

To search for a delivery package, use the command "SEARCHPACKAGE" followed by the package ID.

```text
//input 

SEARCHPACKAGE 3
```

If the package exists, the system will print out all information available about the delivery package.

```text
// example output 

Package ID 3
- Start location: BRI
- Destination: ADL
- Weight: 23.450
- Status: En route, expected arrival time: 2026-03-01T04:47
```

If no such package is found, the application will print out an informative message.

```text
//example output

There is no package with ID 7 in the system.
```

### Updating a delivery route by assigning a free truck to it
To assign a vehicle, use the command "UPDATEDELIVERYROUTE" followed by the action type ASSIGNTRUCK, the route ID, and the truck ID.

The system validates that the truck exists, is currently free (status: FREE), and has sufficient max range to cover the route's total distance.

```text
//input

UPDATEDELIVERYROUTE ASSIGNTRUCK 1 1011
```

```text
//example output

The truck with ID 1011 has been assigned to route with ID 1.
Truck max range: 10000km
Route total distance: 1602km
```

### Updating a delivery route by assigning a package to it

To assign packages, use the command "UPDATEDELIVERYROUTE" followed by the action type ASSIGNPACKAGE, the route ID, and a list of package IDs.

The system checks that the route covers the package's required path and that the truck has sufficient remaining capacity (weight).

```text
//input

UPDATEDELIVERYROUTE ASSIGNPACKAGE 1 3 5
```

```text
//example output

Package ID 3 assigned. Arrival at ADL: 2026-02-16T02:25
Package ID 5 assigned. Arrival at MEL: 2026-02-15T18:05
```

### Viewing information about all delivery packages

To view information about all packages in the system, use the command "VIEWPACKAGES".

```text
//input

VIEWPACKAGES
```

If there are packages in the system, the console will print out all package in order of their ID number. It will list package ID, starting location, destination, weight and status for each package.

```text
//example output

Package ID 3
- Start location: BRI
- Destination: ADL
- Weight: 23.450
- Status: En route, expected arrival time: 2026-03-01T04:47

Package ID 4
- Start location: SYD
- Destination: ADL
- Weight: 679.000- Status: Not assigned to a route yet
```

If there are currently no packages in the system, the app will print out a message in the console.

```text
No delivery packages have been created.
```

- ### Viewing information about unassigned delivery packages

To view information about all unassigned packages in the system, use the command "VIEWUNASSIGNEDPACKAGES".

```text
//input
VIEWUNASSIGNEDPACKAGES
```


The app will list all unassigned packages in order of their ID. It will show package ID, starting location, destination, weight and status for each package.

```text
Package ID 4
- Start location: SYD
- Destination: ADL
- Weight: 679.000
- Status: Not assigned to a route yet

Package ID 5
- Start location: DAR
- Destination: PER
- Weight: 65.000
- Status: Not assigned to a route yet
```

If there are currently no unassigned packages in the system, it will print out a message.

```text
There are currently no unassigned packages.
```

### Viewing information about all trucks

To view information about all trucks in the system you need to use the command "VIEWTRUCKS".

```text
//input
VIEWTRUCKS
```
This is a short example how it would look like, the system will show you every truck's name, capacity, max range and status.

```text
Vehicle ID 1001
- Vehicle name: SCANIA
- Capacity: 42000
- Max Range (km): 8000
- Status: free

Vehicle ID 1002
- Vehicle name: SCANIA
- Capacity: 42000
- Max Range (km): 8000
- Status: free
```

### Viewing information about all delivery routes

To view the delivery routes use the command "VIEWROUTES". It will show every created route.

```text
VIEWROUTES
```
The app will list all of the routes created with information about their stops, total distance, departure time, expected current stop and delivery weight.
```text
Route 1
Stops: 
SYD (2026-02-15T08:00) → MEL (2026-02-15T18:05) → ADL (2026-02-16T02:26)
Total distance: 1602
Departure time: 2026-02-15T08:00
Expected current stop: ADL (2026-02-16T02:26)
Delivery weight: 0.000

Route 2
Stops: 
DAR (2026-02-16T12:00) → ADL (2026-02-17T22:48) → BRI (2026-02-18T20:57)
Total distance: 4954
Departure time: 2026-02-16T12:00
Expected current stop: DAR (2026-02-16T12:00)
Delivery weight: 0.000
```
In case there are no routes created the app will give the following message:

```text
No routes have been created.
```

## Technical Highlights

### Route Calculation
The application features a `RouteCalculator` component that dynamically generates timelines. It calculates the travel duration between cities based on a predefined average speed and distance, ensuring accurate arrival estimates for every stop on a route.

### Distance Repository
The `DistanceRepository` serves as the central knowledge base for Australian geography within the app. It maintains a matrix of distances between major city hubs (e.g., SYD to MEL is 877 km), allowing other components to query specific travel distances efficiently.

### Logistics Repository
The LogisticsRepository serves as the place where classes are created after thay have been validated and after creation they are stored in collections.

## File Structure

```text
Logistics-App/
├── src/
│   └── com.company.oop.logistics/
│       ├── commands/
│       │    ├── contracts/
│       │    │   └── Command.java
│       │    ├── creation/
│       │    │   ├── CreateDeliveryPackageCommand.java
│       │    │   └── CreateDeliveryRouteCommand.java
│       │    ├── enums/
│       │    │   ├── ActionType.java
│       │    │   └── CommandType.java
│       │    ├── search/
│       │    │   ├── SearchPackageCommand.java
│       │    │   └── SearchRouteCommand.java
│       │    ├── update/
│       │    │   └── UpdateDeliveryRouteCommand.java
│       │    ├── view/
│       │    │   ├── ViewDeliveryPackagesCommand.java
│       │    │   ├── ViewRoutesCommand.java
│       │    │   ├── ViewTrucksCommand.java
│       │    │   └── ViewUnassignedPackagesCommand.java
│       │    └── CommandsConstants.java
│       ├── core/
│       │    ├── contracts/
│       │    │   ├── CommandFactory.java
│       │    │   ├── DistanceRepository.java
│       │    │   ├── Engine.java
│       │    │   ├── LogisticsRepository.java
│       │    │   └── RouteCalculator.java
│       │    ├── repositories/
│       │    │   ├── DistanceRepositoryImpl.java
│       │    │   └── LogisticsRepositoryImpl.java
│       │    ├── CommandFactoryImpl.java
│       │    ├── LogisticsEngineImpl.java
│       │    └── RouteCalculatorImpl.java
│       ├── exceptions/
│       │    └── InvalidUserInputException.java
│       ├── models/
│       │    ├── contracts/
│       │    │   ├── DeliveryPackage.java
│       │    │   ├── Identifiable.java
│       │    │   ├── Route.java
│       │    │   ├── RouteStop.java
│       │    │   └── Vehicle.java
│       │    ├── enums/
│       │    │   ├── City.java
│       │    │   ├── PackageStatus.java
│       │    │   ├── RouteStatus.java
│       │    │   ├── VehicleName.java
│       │    │   └── VehicleStatus.java
│       │    ├── AbstractVehicle.java
│       │    ├── ActrosTruck.java
│       │    ├── DeliveryPackageImpl.java
│       │    ├── ManTruck.java
│       │    ├── RouteImpl.java
│       │    ├── RouteStopImpl.java
│       │    └── ScaniaTruck.java
│       ├── utils/
│       │    ├── ListingHelpers.java
│       │    ├── ParsingHelpers.java
│       │    └── ValidationHelpers.java
│       └── StartUp.java
├── tests/
├── ApplicationRequirements.md
├── expected_output.txt
├── img_1.png
├── expected_output.txt
└── README.md

```

## Authors

- Daniel Yordanov
- Kalina Stefanova
- Slavi Petkov
