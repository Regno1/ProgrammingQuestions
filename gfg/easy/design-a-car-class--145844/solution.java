class Car {
    // Define the properties brand, model and year
     private String brand;
     private String model;
     private int year;

    // Constructor
    public Car(String b, String m, int y) {
        // Initialize brand, model, and year
        this.brand= b;
        this.model=m;
        this.year=y;
    }

    // Method to display details
    public void displayDetails() {
        // Print car details in the specified format
            System.out.println("Car Details:");
             System.out.println("Brand: "+this.brand);
              System.out.println("Model: "+this.model);
               System.out.println("Year: "+this.year);
    }
}

class Solution {
    public void fun(String brand, String model, int year) {
        
        // Create Car class and call displayDetails() method
        Car car = new Car(brand, model, year);
        car.displayDetails();
    }
}