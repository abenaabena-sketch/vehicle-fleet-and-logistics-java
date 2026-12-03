public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String registrationNumber, String brand, String model,
                      double dailyRentalRate, boolean hasSidecar) {
        super(registrationNumber, brand, model, dailyRentalRate);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Has Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}
