import java.util.Scanner;
import java.util.InputMismatchException;

public class task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.println("\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + (num1 + num2));
                    break;

                case 2:
                    System.out.println("Result: " + (num1 - num2));
                    break;

                case 3:
                    System.out.println("Result: " + (num1 * num2));
                    break;

                case 4:
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot divide by zero!");
                    }
                    System.out.println("Result: " + (num1 / num2));
                    break;

                case 5:
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot perform modulus by zero!");
                    }
                    System.out.println("Result: " + (num1 % num2));
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numeric input.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Calculator execution completed.");
            sc.close();
        }
    }
}