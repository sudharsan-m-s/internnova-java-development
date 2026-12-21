package studentmanagement;

import studentmanagement.model.Student;
import studentmanagement.service.StudentManager;
import studentmanagement.storage.FileStorage;
import studentmanagement.threads.AutoSaveThread;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static StudentManager manager;


    public static void main(String[] args) {

        FileStorage storage = new FileStorage();
        manager = new StudentManager(storage);
        AutoSaveThread thread = new AutoSaveThread();
        thread.start();
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
    
        int choice = 0;

        do {
            try {
                displayMenu();

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        manager.displayUniqueCourses();
                        break;

                    case 7:
                        manager.sortStudentsByMarks();
                        break;

                    case 8:
                        manager.saveRecords();
                        break;

                    case 9:
                        manager.saveRecords();
                        System.out.println("Thank you for using Student Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice! Enter 1-9.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }

        } while (choice != 9);

        sc.close();
    }

    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Display Unique Courses");
        System.out.println("7. Sort Students by Marks");
        System.out.println("8. Save Records");
        System.out.println("9. Exit");
        System.out.println("===============================");
    }

    private static void addStudent() {

        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (id <= 0 || age <= 0 || marks < 0 || marks > 100 ||
                    name.trim().isEmpty() || course.trim().isEmpty()) {

                System.out.println("Invalid student details!");
                return;
            }

            Student student = new Student(id, name, course, age, marks);

            manager.addStudent(student);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter correct data types.");
            sc.nextLine();
        }
    }

    private static void searchStudent() {

        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            Student student = manager.searchStudent(id);

            if (student != null) {
                System.out.println("\nStudent Found:");
                student.displayDetails();
            } else {
                System.out.println("Student not found!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid Student ID!");
            sc.nextLine();
        }
    }

    private static void updateStudent() {

        try {
            System.out.print("Enter Student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (manager.searchStudent(id) == null) {
                System.out.println("Student not found!");
                return;
            }

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (age <= 0 || marks < 0 || marks > 100 ||
                    name.trim().isEmpty() || course.trim().isEmpty()) {

                System.out.println("Invalid student details!");
                return;
            }

            manager.updateStudent(id, name, age, course, marks);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    private static void deleteStudent() {

        try {
            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            manager.deleteStudent(id);

        } catch (InputMismatchException e) {
            System.out.println("Invalid Student ID!");
            sc.nextLine();
        }
    }
}