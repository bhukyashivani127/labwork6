// Base class
class Vehicle {
    String brand;
    int wheels;
    // Constructor of Vehicle
    Vehicle(String brand, int wheels) {
        this.brand = brand;
        this.wheels = wheels;
    }
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Wheels: " + wheels);
    }
    void maxSpeed() {
        System.out.println("Maximum speed of vehicle");
    }
}

// Subclass Car
class Car extends Vehicle {

    int speed;

    Car(String brand, int wheels, int speed) {
        super(brand, wheels);   // calling parent constructor
        this.speed = speed;
    }

    void maxSpeed() {
        System.out.println("Maximum speed of Car: " + speed + " km/h");
    }
}

// Subclass Bicycle
class Bicycle extends Vehicle {

    int speed;

    Bicycle(String brand, int wheels, int speed) {
        super(brand, wheels);
        this.speed = speed;
    }

    void maxSpeed() {
        System.out.println("Maximum speed of Bicycle: " + speed + " km/h");
    }
}

// Subclass Scooter
class Scooter extends Vehicle {

    int speed;

    Scooter(String brand, int wheels, int speed) {
        super(brand, wheels);
        this.speed = speed;
    }

    void maxSpeed() {
        System.out.println("Maximum speed of Scooter: " + speed + " km/h");
    }
}

// Main class
public class p2 {
    public static void main(String[] args) {

        Car c = new Car("Toyota", 4, 180);
        Bicycle b = new Bicycle("Hero", 2, 40);
        Scooter s = new Scooter("Honda", 2, 90);

        System.out.println("Car Details:");
        c.displayInfo();
        c.maxSpeed();

        System.out.println("\nBicycle Details:");
        b.displayInfo();
        b.maxSpeed();

        System.out.println("\nScooter Details:");
        s.displayInfo();
        s.maxSpeed();
    }
}
