package service;

import Model.*;
import strategy.*;

import java.util.*;

public class RideService {

    private List<Ride> rides = new ArrayList<>();
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;
    private DriverService driverService;

    public RideService(RideMatchingStrategy matchingStrategy,
                       FareStrategy fareStrategy,
                       DriverService driverService) {
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
        this.driverService = driverService;
    }

    public Ride requestRide(String rideId, Rider rider, double distance) {
        Ride ride = new Ride(rideId, rider, distance);

        Driver driver = matchingStrategy.findDriver(rider, driverService.getAvailableDrivers());

        if (driver != null) {
            driver.setAvailable(false);
            ride.assignDriver(driver);
        }

        rides.add(ride);
        return ride;
    }

    public FareReceipt completeRide(String rideId) {
        for (Ride ride : rides) {
            if (ride.getId().equals(rideId)) {
                ride.complete();
                ride.getDriver().setAvailable(true);
                double amount = fareStrategy.calculateFare(ride);
                return new FareReceipt(rideId, amount);
            }
        }
        return null;
    }

    public List<Ride> getAllRides() {
        return rides;
    }
}