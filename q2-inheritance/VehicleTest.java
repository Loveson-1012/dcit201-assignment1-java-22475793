// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Accra - Madina"),
            new Taxi("GT-2222-25", 8.0, true),
            new IntercityBus("GR-3333-24", 45, 20.0, "MetroLink"),
            new VipBus("GR-4444-24", 36, 30.0, "VIP Express", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
