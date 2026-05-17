package Model;

public class Driver {
    private String id;
    private String name;
    private String location;
    private boolean available;

    public Driver(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.available = true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}