package Model;


import java.time.LocalDateTime;

public class FareReceipt {
    private String rideId;
    private double amount;
    private LocalDateTime generatedAt;

    public FareReceipt(String rideId, double amount) {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    public String toString() {
        return "RideID: " + rideId + ", Fare: " + amount + ", Time: " + generatedAt;
    }
}