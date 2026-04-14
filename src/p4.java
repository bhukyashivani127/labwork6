
    // Abstract Class
abstract class Car {
    String brand;
    Car(String brand) {
        this.brand = brand;
    }
    void displayBrand() {
        System.out.println("Car Brand: " + brand);
    }
    // Abstract methods
    abstract void avg();   // mileage
    abstract void mode();  // model type
}
// Subclass 1
class Maruti extends Car {
    Maruti(String brand) {
        super(brand);
    }
    // Implementing abstract methods
    void avg() {
        System.out.println("Maruti Average: 20 km/l");
    }
    void mode() {
        System.out.println("Maruti Mode: Manual");
    }
}
// Subclass 2
class Santro extends Car {
    Santro(String brand) {
        super(brand);
    }
    // Implementing abstract methods
    void avg() {
        System.out.println("Santro Average: 18 km/l");
    }
    void mode() {
        System.out.println("Santro Mode: Automatic");
    }
}


// Main class
public class p4 {

    public static void main(String[] args) {

        // Reference of abstract class pointing to subclass object
        Car c;

        System.out.println("----- Maruti Details -----");
        c = new Maruti("Maruti");
        c.displayBrand();
        c.avg();
        c.mode();

        System.out.println("\n----- Santro Details -----");
        c = new Santro("Santro");
        c.displayBrand();
        c.avg();
        c.mode();
    }
}

