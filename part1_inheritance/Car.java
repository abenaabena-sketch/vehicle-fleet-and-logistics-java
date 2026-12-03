public class Car extends Vehicle {
    private int numberOfDoors;
    private String transmissionType;

    public Car(String registrationNumber, String brand, String model,
               double dailyRentalRate, int numberOfDoors, String transmissionType) {
        super(registrationNumber, brand, model, dailyRentalRate);
        this.numberOfDoors = numberOfDoors;
        this.transmissionType = transmissionType;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Transmission: " + transmissionType);
    }
}

