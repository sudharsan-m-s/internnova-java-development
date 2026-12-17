public class task2{
    public static void main(String[] args) {

        int sum = 0;

        System.out.println("Numbers from 1 to 100:");

        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nEven Numbers:");

        int even = 2;

        while (even <= 100) {
            System.out.print(even + " ");
            even += 2;
        }

        System.out.println("\n\nOdd Numbers:");

        int odd = 1;

        do {
            System.out.print(odd + " ");
            odd += 2;
        } while (odd <= 100);

        for (int i = 1; i <= 100; i++) {
            sum += i;
        }

        System.out.println("\n\nSum of numbers: " + sum);
    }
}