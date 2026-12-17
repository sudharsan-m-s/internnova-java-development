import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int[] marks = new int[5];

        int total = 0;
        int highest, lowest;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = s.nextInt();

            total += marks[i];
        }

        highest = marks[0];
        lowest = marks[0];

        for (int i = 1; i < 5; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        System.out.println("\n----- Student Marks -----");

        System.out.print("Marks: ");

        for (int i = 0; i < 5; i++) {
            System.out.print(marks[i] + " ");
        }

        double average = total / 5.0;

        System.out.println("\nTotal Marks   : " + total);
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        s.close();
    }
}