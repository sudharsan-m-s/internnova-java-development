class Student {
    String studentName;
    int rollNumber;
    String branch;
    double cgpa;

    void displayDetails() {
        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNumber);
        System.out.println("Branch       : " + branch);
        System.out.println("CGPA         : " + cgpa);
        System.out.println("---------------------------");
    }
}

public class task1 {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.studentName = "Loki";
        s1.rollNumber = 266;
        s1.branch = "CSE";
        s1.cgpa = 9.47;

        Student s2 = new Student();
        s2.studentName = "Steve Rogers";
        s2.rollNumber = 312;
        s2.branch = "CSE";
        s2.cgpa = 9.25;

        Student s3 = new Student();
        s3.studentName = "Thor";
        s3.rollNumber = 311;
        s3.branch = "CSE";
        s3.cgpa = 9.10;

        System.out.println("STUDENT MANAGEMENT SYSTEM");


        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}