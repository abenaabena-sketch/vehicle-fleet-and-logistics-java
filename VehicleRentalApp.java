public class VehicleRentalApp {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Car("CAR-001", "Toyota", "Corolla", 45.0, 4, "Automatic"),
            new Car("CAR-002", "Honda", "Civic", 50.0, 4, "Manual"),
            new Motorcycle("MOT-001", "Yamaha", "MT-07", 30.0, false),
            new Motorcycle("MOT-002", "Royal Enfield", "Classic 350", 25.0, true)
        };

        System.out.println("=== Fleet Details ===");
        for (Vehicle v : fleet) {
            v.displayDetails();
            System.out.println("---------------------");
        }

        System.out.println("=== Rental Costs ===");
        int[] periods = {1, 3, 7};
        for (Vehicle v : fleet) {
            for (int d : periods) {
                System.out.printf("%s (%s %s) for %d day(s): %.2f%n",
                    v.getRegistrationNumber(), v.getBrand(), v.getModel(), d, v.calculateRentalCost(d));
            }
        }

        System.out.println("\n=== Invalid Input Tests ===");
        try {
            fleet[0].calculateRentalCost(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Zero days: " + e.getMessage());
        }
        try {
            fleet[0].calculateRentalCost(-2);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative days: " + e.getMessage());
        }
        try {
            new Car("CAR-003", "Ford", "Focus", 0, 4, "Manual");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid rate: " + e.getMessage());
        }
    }
}