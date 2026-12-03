public class RefrigeratedShipment extends Shipment {
    private double costPerKg;
    private double refrigerationFee;

    public RefrigeratedShipment(String shipmentId, String destination, double weight,
                                double costPerKg, double refrigerationFee) {
        super(shipmentId, destination, weight);
        this.costPerKg = costPerKg;
        this.refrigerationFee = refrigerationFee;
    }

    @Override
    public double calculateDeliveryCost() {
        return weight * costPerKg + refrigerationFee;
    }
}
