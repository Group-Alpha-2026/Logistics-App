1. CreateDeliveryPackage SYD SYD 10 Self
   - we allow start and end location to be the same
2. CreateDeliveryRoute SYD 15-02-2026T08:00 SYD
   - routecalc allows a route that goes nowhere
3. ViewRoutes Output fix:
- ViewRoutes
  Route 4
  Stops:
  com.company.oop.logistics.models.RouteStopImpl@34c45dca → com.company.oop.logistics.models.RouteStopImpl@52cc8049
  Total distance: 877
  Departure time: 2026-02-15T08:00
  Delivery weight: 0.000
4. DISCUSS - should we separate routes and packages IDs?
5. We can assign two trucks to a route.
6. UpdateDeliveryRoute fix : maybe due to Stops that are returned?
7. ViewPackage by ID missing?
8. UpdateDeliveryRoute ASSIGNPACKAGE 7 20
   No such Id / should bePACKAGE_DOES_NOT_EXIST
 
9. UpdateDeliveryRoute ASSIGNTRUCK
   Index 1 out of bounds for length 1 Validation Args?
9. Unclear: UpdateDeliveryRoute ASSIGNPACKAGE 7 8 9 10
   No such Id