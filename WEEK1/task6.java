import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accept different data types
        System.out.print("Enter an integer value: ");
        int integerValue = scanner.nextInt();

        System.out.print("Enter a float value: ");
        float floatValue = scanner.nextFloat();

        System.out.print("Enter a double value: ");
        double doubleValue = scanner.nextDouble();

        System.out.println("\n----- Original Values -----");
        System.out.println("Integer : " + integerValue);
        System.out.println("Float   : " + floatValue);
        System.out.println("Double  : " + doubleValue);

        // Implicit type casting
        float intToFloat = integerValue;
        double intToDouble = integerValue;
        double floatToDouble = floatValue;

        System.out.println("\n----- Implicit Type Casting -----");
        System.out.println("int to float    : " + integerValue + " -> " + intToFloat);
        System.out.println("int to double   : " + integerValue + " -> " + intToDouble);
        System.out.println("float to double : " + floatValue + " -> " + floatToDouble);

        // Explicit type casting
        int floatToInt = (int) floatValue;
        int doubleToInt = (int) doubleValue;
        float doubleToFloat = (float) doubleValue;

        System.out.println("\n----- Explicit Type Casting -----");
        System.out.println("float to int    : " + floatValue + " -> " + floatToInt);
        System.out.println("double to int   : " + doubleValue + " -> " + doubleToInt);
        System.out.println("double to float : " + doubleValue + " -> " + doubleToFloat);

        scanner.close();
    }
}