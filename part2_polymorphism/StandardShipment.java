public class StandardShipment extends Shipment {
    private double costPerKg;

    public StandardShipment(String shipmentId, String destination, double weight, double costPerKg) {
        super(shipmentId, destination, weight);
        this.costPerKg = costPerKg;
    }

    @Override
    public double calculateDeliveryCost() {
        return weight * costPerKg;
    }
}