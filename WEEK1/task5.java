public class task5 {
    public static void main(String[] args) {

        // Implicit type casting
        int integerValue = 25;
        double doubleValue = integerValue;

        System.out.println("----- Implicit Type Casting -----");
        System.out.println("Before (int)    : " + integerValue);
        System.out.println("After (double)  : " + doubleValue);

        // Explicit type casting
        double decimalValue = 45.78;
        int convertedValue = (int) decimalValue;

        System.out.println("\n----- Explicit Type Casting -----");
        System.out.println("Before (double) : " + decimalValue);
        System.out.println("After (int)     : " + convertedValue);
    }
}