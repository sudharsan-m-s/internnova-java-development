class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name        : " + name);
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Salary      : " + salary);
    }
}

// Child Class 1
class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, int id, double salary, String language) {
        super(name, id, salary);
        programmingLanguage = language;
    }

    void displayDeveloper() {
        System.out.println("\nDEVELOPER DETAILS");
        displayDetails();
        System.out.println("Language    : " + programmingLanguage);
    }
}

// Child Class 2
class Manager extends Employee {
    int teamSize;

    Manager(String name, int id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    void displayManager() {
        System.out.println("\nMANAGER DETAILS");
        displayDetails();
        System.out.println("Team Size   : " + teamSize);
    }
}

public class task4 {
    public static void main(String[] args) {

        Developer d1 = new Developer("Sudharsan", 101, 40000, "Java");

        Manager m1 = new Manager("Arun", 102, 60000, 10);

        d1.displayDeveloper();
        m1.displayManager();
    }
}