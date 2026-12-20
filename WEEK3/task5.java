// Method Overloading
class Calculator {

    int calculate(int a, int b) {
        return a + b;
    }

    double calculate(double a, double b) {
        return a + b;
    }

    int calculate(int a, int b, int c) {
        return a + b + c;
    }
}

// Method Overriding
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts using a key");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts using a self-start button");
    }
}

public class task5 {
    public static void main(String[] args) {

        // Method Overloading
        Calculator c = new Calculator();

        System.out.println("METHOD OVERLOADING");
        System.out.println("Sum of two integers: " + c.calculate(10, 20));

        System.out.println("Sum of two decimals: " + c.calculate(10.5, 20.5));

        System.out.println("Sum of three integers: " + c.calculate(10, 20, 30));

        // Method Overriding
        System.out.println("\nMETHOD OVERRIDING");

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v2.start();
    }
}