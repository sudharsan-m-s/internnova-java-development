import studentmanagement.Student;

public class task1 {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Sudharsan", "Computer Science");

        System.out.println("Student Details");
        System.out.println("----------------");

        s1.displayStudent();
    }
}