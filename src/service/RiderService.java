package service;

import Model.Rider;
import java.util.*;

public class RiderService {

    private Map<String, Rider> riders = new HashMap<>();

    public void registerRider(String id, String name, String location) {
        riders.put(id, new Rider(id, name, location));
    }

    public Rider getRider(String id) {
        return riders.get(id);
    }
}