public class Shipment {
    protected String shipmentId;
    protected String destination;
    protected double weight;

    public Shipment(String shipmentId, String destination, double weight) {
        this.shipmentId = shipmentId;
        this.destination = destination;
        this.weight = weight;
    }

    public double calculateDeliveryCost() {
        // Base implementation, can be overridden by subclasses
        return 0.0;
    }
    public void displayShipmentDetails() {
    System.out.println("ID: " + shipmentId);
    System.out.println("Destination: " + destination);
    System.out.println("Weight: " + weight + " kg");
}
}

