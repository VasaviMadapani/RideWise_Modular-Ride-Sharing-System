import Model.*;
import service.*;
import strategy.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();

        RideService rideService = new RideService(
                new NearestDriverStrategy(),
                new DefaultFareStrategy(),
                driverService
        );

        while (true) {
            System.out.println("\n1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Rider ID: ");
                    String rid = sc.nextLine();
                    System.out.print("Name: ");
                    String rname = sc.nextLine();
                    System.out.print("Location: ");
                    String rloc = sc.nextLine();
                    riderService.registerRider(rid, rname, rloc);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Driver ID: ");
                    String did = sc.nextLine();
                    System.out.print("Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Location: ");
                    String dloc = sc.nextLine();
                    driverService.registerDriver(did, dname, dloc);
                    break;

                case 3:
                    driverService.getAvailableDrivers().forEach(d ->
                            System.out.println(d.getId() + " - " + d.getName()));
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Ride ID: ");
                    String rideId = sc.nextLine();
                    System.out.print("Rider ID: ");
                    String riderId = sc.nextLine();
                    System.out.print("Distance: ");
                    double dist = sc.nextDouble();

                    Ride ride = rideService.requestRide(rideId,
                            riderService.getRider(riderId),
                            dist);

                    System.out.println("Ride status: " + ride.getStatus());
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Ride ID: ");
                    String compId = sc.nextLine();

                    FareReceipt receipt = rideService.completeRide(compId);
                    System.out.println(receipt);
                    break;

                case 6:
                    rideService.getAllRides().forEach(r ->
                            System.out.println(r.getId() + " - " + r.getStatus()));
                    break;

                case 7:
                    return;
            }
        }
    }
}