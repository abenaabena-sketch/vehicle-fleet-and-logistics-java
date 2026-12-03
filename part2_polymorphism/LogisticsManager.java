import java.util.ArrayList;
import java.util.List;

public class LogisticsManager {
    public static void main(String[] args) {
        List<Shipment> shipments = new ArrayList<>();
        shipments.add(new StandardShipment("STD-001", "Chicago", 10, 2.5));
        shipments.add(new StandardShipment("STD-002", "Boston", 25, 2.0));
        shipments.add(new FragileShipment("FRG-001", "Denver", 8, 3.5, 15.0));
        shipments.add(new FragileShipment("FRG-002", "Miami", 12, 3.0, 20.0));
        shipments.add(new RefrigeratedShipment("REF-001", "Seattle", 30, 4.0, 40.0));
        shipments.add(new RefrigeratedShipment("REF-002", "Austin", 18, 4.5, 35.0));

        System.out.println("=== Shipment Details ===");
        for (Shipment s : shipments) {
            s.displayShipmentDetails();
            System.out.println("---------------------");
        }

        System.out.println("=== Delivery Costs ===");
        double total = 0;
        for (Shipment s : shipments) { // runtime polymorphism
            double cost = s.calculateDeliveryCost();
            System.out.printf("%s -> %.2f%n", s.getClass().getSimpleName(), cost);
            total += cost;
        }
        System.out.printf("Total delivery cost: %.2f%n", total);
    }
}
