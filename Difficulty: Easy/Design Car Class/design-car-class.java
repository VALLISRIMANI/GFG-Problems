class Car {
    // Define the properties brand, model and year
     String brand;
     String model;
     int year;

    // Constructor
    public Car(String b, String m, int y) {
        // Initialize brand, model, and year
        brand = b;
        model = m;
        year = y;
    }

    // Method to display details
    public void displayDetails() {
        // Print car details in the specified format
        System.out.println("Car Details:\nBrand: " + this.brand + "\nModel: " + this.model + "\nYear: " + this.year);
        
    }
}

class Solution {
    public void fun(String brand, String model, int year) {
        
        // Create Car class and call displayDetails() method
        Car car = new Car(brand, model, year);
        car.displayDetails();
    }
}