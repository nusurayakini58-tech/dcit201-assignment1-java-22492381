// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 10.00),
            new Trotro("GR-5678-24", 18, 8.00, "Madina to Accra"),
            new Taxi("GR-9012-24", 12.00, true),
            new IntercityBus("GR-3456-24", 50, 25.00, "VIP Jeoun"),
            new VipBus("GR-7890-24", 40, 30.00, "OA Travel", true)
        };

        double distance = 20.0;

        System.out.println("========== VEHICLE FARE DETAILS ==========");
        System.out.println("Distance: " + distance + " km\n");

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare: GHS %.2f%n", vehicle.calculateFare(distance));
            System.out.println("------------------------------------------");
        }
    }
}