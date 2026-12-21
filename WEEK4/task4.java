import java.util.HashMap;

public class task4 {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Wanda");
        students.put(102, "Vision");
        students.put(103, "Ultron");
        students.put(104, "Edith");
        students.put(105, "Friday");

        System.out.println("Student Records:");
        System.out.println(students);

        int searchID = 103;

        if (students.containsKey(searchID)) {
            System.out.println("\nStudent Found: " + students.get(searchID));
        } else {
            System.out.println("\nStudent ID not found.");
        }

        students.remove(102);

        System.out.println("\nUpdated Student Records:");
        System.out.println(students);
    }
}