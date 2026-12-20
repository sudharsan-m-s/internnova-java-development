class Employee {
    int employeeId;
    String employeeName;
    String department;
    double salary;

    // Default Constructor
    Employee() {
        employeeId = 0;
        employeeName = "Not Assigned";
        department = "Not Assigned";
        salary = 0.0;
    }

    // Parameterized Constructor
    Employee(int id, String name, String dept, double sal) {
        employeeId = id;
        employeeName = name;
        department = dept;
        salary = sal;
    }

    void displayDetails() {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
        System.out.println("Salary        : " + salary);
        System.out.println("---------------------------");
    }
}

public class task2 {
    public static void main(String[] args) {

        // Object using Default Constructor
        Employee e1 = new Employee();

        // Object using Parameterized Constructor
        Employee e2 = new Employee(101, "Arun", "Development", 35000);

        System.out.println("EMPLOYEE INFORMATION");
        System.out.println("====================");

        e1.displayDetails();
        e2.displayDetails();
    }
}