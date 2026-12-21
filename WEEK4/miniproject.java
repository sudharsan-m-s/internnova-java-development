import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;

class Student {

    int id;
    String name;
    String course;
    int age;

    Student(int id, String name, String course, int age) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.age = age;
    }

    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("ID: ").append(id);
        sb.append(" | Name: ").append(name);
        sb.append(" | Course: ").append(course);
        sb.append(" | Age: ").append(age);

        return sb.toString();
    }
}

public class miniproject {

    static HashMap<Integer, Student> students = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (id <= 0) {
                System.out.println("Invalid Student ID!");
                return;
            }

            if (students.containsKey(id)) {
                System.out.println("Student ID already exists!");
                return;
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            if (name.trim().isEmpty() || course.trim().isEmpty() || age <= 0) {
                System.out.println("Invalid student details!");
                return;
            }

            Student student = new Student(id, name, course, age);

            students.put(id, student);

            System.out.println("Student added successfully!");

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numeric input.");
            sc.nextLine();
        }
    }

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== Student Records =====");

        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    public static void searchStudent() {

        try {
            System.out.print("Enter Student ID to search: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (id <= 0) {
                System.out.println("Invalid Student ID!");
                return;
            }

            if (students.containsKey(id)) {
                System.out.println("Student Found:");
                System.out.println(students.get(id));
            } else {
                System.out.println("Student not found!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Enter a valid Student ID.");
            sc.nextLine();
        }
    }

    public static void removeStudent() {

        try {
            System.out.print("Enter Student ID to remove: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (id <= 0) {
                System.out.println("Invalid Student ID!");
                return;
            }

            if (students.remove(id) != null) {
                System.out.println("Student removed successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Enter a valid Student ID.");
            sc.nextLine();
        }
    }

    public static void displayUniqueCourses() {

        HashSet<String> courses = new HashSet<>();

        for (Student s : students.values()) {
            courses.add(s.course);
        }

        System.out.println("\n===== Unique Courses =====");

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            for (String course : courses) {
                System.out.println(course);
            }
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println("\n===== Student Record Manager =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Remove Student");
                System.out.println("5. Display Unique Courses");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        removeStudent();
                        break;

                    case 5:
                        displayUniqueCourses();
                        break;

                    case 6:
                        System.out.println("Exiting Student Record Manager...");
                        break;

                    default:
                        System.out.println("Invalid menu choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a numeric menu choice.");
                sc.nextLine();
            }

        } while (choice != 6);

        sc.close();
    }
}