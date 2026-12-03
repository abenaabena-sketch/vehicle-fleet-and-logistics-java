public class Vehicle {
    private String registrationNumber;
    private String brand;
    private String model;
    private double dailyRentalRate;

    public Vehicle(String registrationNumber, String brand, String model, double dailyRentalRate) {
        if (dailyRentalRate <= 0) {
            throw new IllegalArgumentException("Daily rental rate must be greater than zero.");
        }
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.dailyRentalRate = dailyRentalRate;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyRentalRate() { return dailyRentalRate; }

    public void displayDetails() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.printf("Daily Rate: %.2f%n", dailyRentalRate);
    }

    public double calculateRentalCost(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than zero.");
        }
        return dailyRentalRate * days;
    }
}