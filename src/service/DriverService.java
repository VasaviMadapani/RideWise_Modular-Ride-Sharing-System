package service;

import Model.Driver;
import java.util.*;

public class DriverService {

    private Map<String, Driver> drivers = new HashMap<>();

    public void registerDriver(String id, String name, String location) {
        drivers.put(id, new Driver(id, name, location));
    }

    public List<Driver> getAvailableDrivers() {
        List<Driver> list = new ArrayList<>();
        for (Driver d : drivers.values()) {
            if (d.isAvailable()) list.add(d);
        }
        return list;
    }

    public Driver getDriver(String id) {
        return drivers.get(id);
    }
}