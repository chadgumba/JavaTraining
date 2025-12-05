/**
 * 
 */
package com.bpi.M2_ACTIVITY3;

/**
 * 
 */
//Non-public Car class (can be in the same file as Exercise1)
/* class Car {
 // 1) Attributes (fields)
 private String brand;
 private String model;
 private int year;
 private double fuelLevel; // in liters

 // 2) No-Args Constructor
 public Car() {
     // Set sensible defaults
     this.brand = "Unknown";
     this.model = "Unknown";
     this.year = 0;
     this.fuelLevel = 0.0;
 }

 // 3) Parameterized Constructor
 public Car(String brand, String model, int year, double fuelLevel) {
     this.brand = brand;
     this.model = model;
     this.year = year;
     this.fuelLevel = fuelLevel;
 }

 // 4) A method (behavior) — drive reduces fuel and prints status
 public void drive(double kilometers) {
     // Simple assumption: 10 km per liter
     double fuelNeeded = kilometers / 10.0;

     if (fuelNeeded <= fuelLevel) {
         fuelLevel -= fuelNeeded;
         System.out.printf(
             "%s %s drove %.1f km. Fuel used: %.2f L. Remaining fuel: %.2f L.%n",
             brand, model, kilometers, fuelNeeded, fuelLevel
         );
     } else {
         System.out.printf(
             "Not enough fuel to drive %.1f km! %s %s has only %.2f L. DO NOT DRIVE!%n",
             kilometers, brand, model, fuelLevel
         );
     }
 }

 // 5) Additional helpful methods (getters/setters and toString)
 public String getBrand() { return brand; }
 public void setBrand(String brand) { this.brand = brand; }

 public String getModel() { return model; }
 public void setModel(String model) { this.model = model; }

 public int getYear() { return year; }
 public void setYear(int year) { this.year = year; }

 public double getFuelLevel() { return fuelLevel; }
 public void setFuelLevel(double fuelLevel) { this.fuelLevel = fuelLevel; }

 @Override
 public String toString() {
     return String.format("Car{brand='%s', model='%s', year=%d, fuel=%.2f L}",
                          brand, model, year, fuelLevel);
 }
} */

//Public class with main method to run the demo
public class Exercise1 {
 public static void main(String[] args) {
     // 6) Instantiate two cars

     // a) No-Args Constructor, then assign values using setters
     Car car1 = new Car();
     car1.setBrand("Toyota");
     car1.setModel("Vios");
     car1.setYear(2018);
     car1.setFuelLevel(5.0);

     // b) Parameterized Constructor (values provided directly)
     Car car2 = new Car("Honda", "Civic", 2022, 12.0);

     // Print initial states
     System.out.println("Initial cars stats:");
     System.out.println(car1);
     System.out.println(car2);

     // 7) Call the method (drive) on both cars
     System.out.println("\nTEST1: Driving for 30km and 150km, respectively at 10km per Liter fuel efficiency...");
     car1.drive(30); // should consume 3.0 L (10 km/L)
     car2.drive(150); // should consume 15.0 L, but check fuel

     // Print final states
     System.out.println("\nFinal cars stats after Test1:");
     System.out.println(car1);
     System.out.println(car2);
 }
}

