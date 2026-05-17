package strategy;

import Model.Ride;

public interface FareStrategy {
    double calculateFare(Ride ride);
}