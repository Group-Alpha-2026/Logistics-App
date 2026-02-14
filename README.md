### 1. CreateDeliveryRouteCommand
This is the command that makes the routes. Input format `CreateDeliveryRoute SYD <Date> MEL` and it creates a new route ID.
- It uses the Calculator to figure out the time.
- It saves the route so we can find it later.
- Example: CreateDeliveryRoute SYD 15-02-2026T08:00 MEL ADL

### 2. SearchRouteCommand
This one was kinda hard. It looks for a route between two cities.
- If you type `SearchRoute SYD MEL`, it finds the route you made in step 1.
- If there is no route, it says "No suitable routes found".

### 3. UpdateDeliveryRouteCommand
It assigns a truck/package to a route.
- You need a route ID and a truck ID.
- It checks if the truck has enough range and capacity.
- Example: UpdateDeliveryRoute 1 1011

### 4. RouteCalculator
- It calculates how long it takes to get from City A to City B.
- `calculateTimeline` is the main method here.

### 5. DistanceRepository
This file is just a map .
- It knows that Sydney to Melbourne is 877 km.
- The other classes ask this file for the numbers.