abstract class Shape {

    abstract double calculateArea();

    void displayMessage() {
        System.out.println("Calculating Shape Area");
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }
}

public class task3 {

    public static void main(String[] args) {

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 6);

        circle.displayMessage();
        System.out.println("Circle Area: " + circle.calculateArea());

        rectangle.displayMessage();
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
    }
}