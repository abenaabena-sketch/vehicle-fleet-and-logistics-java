# Lab Assignment: Inheritance and Polymorphism in Java

## **PART 1: INHERITANCE**

# **1. Problem Statement**

A vehicle rental company needs a system to manage its different categories of rental vehicles. The company rents out cars and motorcycles, and each vehicle shares common information such as its registration number, brand, model, and rental rate. However, each category also has specific information.

Develop a **Vehicle Fleet Management System** using inheritance to represent the common properties of vehicles while allowing each vehicle category to maintain its own additional details.

## **2. System Requirements**

### **Stage A: Base Class**

Create a class named `Vehicle` with the following:

**Private fields:**

- `registrationNumber` (String): Unique registration number of the vehicle.
- `brand` (String): Manufacturer of the vehicle.
- `model` (String): Model of the vehicle.
- `dailyRentalRate` (double): Amount charged per rental day.

**Constructor:**

- A four-argument constructor to initialize all fields.
- Ensure that the daily rental rate is greater than zero.

**Methods:**

- Getters for all private fields.
- `displayDetails()`: Displays the vehicle's registration number, brand, model, and daily rental rate.
- `calculateRentalCost(int days)`: Calculates the rental cost based on the number of rental days.

**GitHub Commit:** Commit and push your completed `Vehicle` class before proceeding to Stage B.

### **Stage B: Subclasses and Inheritance**

Create the following subclasses:

**1. Car (Subclass of Vehicle)**

Additional private fields:

- `numberOfDoors` (int): Number of doors.
- `transmissionType` (String): Transmission type, such as Automatic or Manual.

Requirements:

- Create a constructor that initializes all fields, including inherited fields.
- Override `displayDetails()` to display the vehicle information alongside the number of doors and transmission type.

**2. Motorcycle (Subclass of Vehicle)**

Additional private fields:

- `engineCapacity` (int): Engine capacity in cubic centimetres (cc).
- `hasSidecar` (boolean): Indicates whether the motorcycle has a sidecar.

Requirements:

- Create a constructor that initializes all fields, including inherited fields.
- Override `displayDetails()` to display the vehicle information alongside the engine capacity and sidecar status.

**GitHub Commit:** Commit and push the `Car` and `Motorcycle` classes after implementing their inheritance relationships.

### **Stage C: Main Class and Testing**

Create a main class named `VehicleRentalApp`.

Perform the following operations:

1. Create at least two `Car` objects and two `Motorcycle` objects with different details.
2. Display the details of all vehicles.
3. Calculate the rental cost for each vehicle for different rental periods.
4. Test the system with a rental period of zero days and ensure that invalid rental periods are handled appropriately.

**GitHub Commit:** Commit and push the main class and all completed testing.

## **PART 2: POLYMORPHISM**

# **1. Problem Statement**

A logistics company transports different categories of goods, including standard parcels, fragile packages, and refrigerated goods. Each category has a different transportation cost calculation based on its weight and handling requirements.

Develop a **Logistics Delivery Cost System** that uses polymorphism to calculate delivery costs differently depending on the type of shipment being processed.

## **2. System Requirements**

### **Stage A: Base or Abstract Class**

Create an abstract class named `Shipment`.

**Protected fields:**

- `shipmentId` (String): Unique shipment identification number.
- `destination` (String): Delivery destination.
- `weight` (double): Weight of the shipment in kilograms.

**Constructor:**

- A three-argument constructor to initialize all fields.
- Ensure that the shipment weight is greater than zero.

**Methods:**

- `calculateDeliveryCost()`: An abstract method that returns the delivery cost.
- `displayShipmentDetails()`: Displays the shipment identification number, destination, and weight.

**GitHub Commit:** Commit and push the completed `Shipment` class.

### **Stage B: Polymorphic Implementations**

Create the following subclasses:

**1. StandardShipment**

Additional field:

\- `costPerKg` (double): Delivery charge per kilogram.

Requirements:

\- Override `calculateDeliveryCost()` to calculate the cost as weight multiplied by cost per kilogram.

**2. FragileShipment**

Additional field:

\- `insuranceFee` (double): Additional insurance charge.

Requirements:

\- Override `calculateDeliveryCost()` to calculate the standard weight-based delivery charge and add the insurance fee.

**3. RefrigeratedShipment**

Additional fields:

- `costPerKg` (double): Delivery charge per kilogram.
- `coolingFee` (double): Additional refrigeration charge.

Requirements:

\- Override `calculateDeliveryCost()` to calculate the weight-based delivery charge and add the cooling fee.

**GitHub Commit:** Commit and push all three shipment subclasses.

### **Stage C: Main Class and Testing**

Create a class named `LogisticsManager`.

**Requirements:**

- Create a collection of `Shipment` objects containing different shipment types.
- Add at least two objects of each shipment category.
- Display the details of every shipment.
- Loop through the collection and call `calculateDeliveryCost()` for each object.
- Display the total delivery cost for all shipments.

Your implementation must demonstrate runtime polymorphism through a base-class reference referring to different subclass objects.

**GitHub Commit:** Commit and push the `LogisticsManager` class and completed testing.

# **3. Submission Requirements**

Push your complete source code to your assigned GitHub repository before the submission deadline. Ensure all required files are committed and pushed successfully.

Once the deadline passes, access to the submission repository will be restricted, and you will no longer be able to push or submit changes. Late submissions will not be accepted.

# **4. Academic Integrity**

### **AI Usage Prohibition**

Do not use AI tools to generate, write, or complete this lab. Violating this rule will attract heavy penalties that will directly affect your assignment mark.

### **Plagiarism**

Do not copy code from other students, online sources, or previously submitted assignments. Plagiarism will attract heavy penalties that will directly affect your assignment mark.

### **Code Defence**

You must understand and be able to explain every part of your submitted code. You may be required to demonstrate your application and answer questions about your implementation. Inability to adequately explain your code may trigger penalties on your assignment mark.
