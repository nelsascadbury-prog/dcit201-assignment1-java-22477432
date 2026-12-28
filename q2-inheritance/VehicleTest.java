// Name:Nelsa Cadbury
// Student ID: 22477432
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5, "Madina - Circle"),
            new Taxi("GT-555-23", 10, true),
            new IntercityBus("AS-900-22", 50, 50, "STC"),
            new VipBus("GW-77-25", 30, 50, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
