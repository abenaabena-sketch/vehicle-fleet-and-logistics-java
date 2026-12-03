public class FragileShipment extends Shipment {
    private double costPerKg;
    private double insuranceFee;

    public FragileShipment(String shipmentId, String destination, double weight,
                           double costPerKg, double insuranceFee) {
        super(shipmentId, destination, weight);
        this.costPerKg = costPerKg;
        this.insuranceFee = insuranceFee;
    }

    @Override
    public double calculateDeliveryCost() {
        return weight * costPerKg + insuranceFee;
    }
}
