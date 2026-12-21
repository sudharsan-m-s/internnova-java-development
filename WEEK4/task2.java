import java.util.ArrayList;
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        students.add("Steve");
        students.add("Thor");
        students.add("Doom");
        students.add("Tony");
        students.add("Stephen");

        System.out.println("Student Names: " + students);

        System.out.print("Enter student name to remove: ");
        String removeName = sc.nextLine();

        if (students.remove(removeName)) {
            System.out.println(removeName + " removed successfully.");
        } else {
            System.out.println("Student not found.");
        }

        System.out.print("Enter student name to search: ");
        String searchName = sc.nextLine();

        if (students.contains(searchName)) {
            System.out.println(searchName + " found.");
        } else {
            System.out.println(searchName + " not found.");
        }

        System.out.println("\nFinal Student List: " + students);

        sc.close();
    }
}