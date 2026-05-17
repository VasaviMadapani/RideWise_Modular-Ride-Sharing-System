package strategy;

import Model.Driver;
import Model.Rider;
import java.util.List;

public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}