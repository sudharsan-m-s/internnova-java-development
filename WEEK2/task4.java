import java.util.Scanner;

public class task4 {

    static double square(double n) {
        return n * n;
    }

    static double cube(double n) {
        return n * n * n;
    }

    static double average(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    static double maximum(double a, double b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double n = in.nextDouble();

        System.out.print("Enter three numbers: ");
        double a = in.nextDouble();
        double b = in.nextDouble();
        double c = in.nextDouble();

        System.out.print("Enter two numbers: ");
        double x = in.nextDouble();
        double y = in.nextDouble();

        System.out.println("\nSquare   : " + square(n));
        System.out.println("Cube     : " + cube(n));
        System.out.println("Average  : " + average(a, b, c));
        System.out.println("Maximum  : " + maximum(x, y));

        in.close();
    }
}