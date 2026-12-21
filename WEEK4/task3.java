import java.util.HashSet;

public class task3 {

    public static void main(String[] args) {

        HashSet<String> courses = new HashSet<>();

        courses.add("Java");
        courses.add("Python");
        courses.add("C Programming");
        courses.add("Web Development");
        courses.add("Data Structures");
        courses.add("Machine Learning");
        courses.add("Database Management");

        courses.add("Java");
        courses.add("Python");

        System.out.println("Unique Courses:");
        System.out.println(courses);

        System.out.println("\nTotal Unique Courses: " + courses.size());

        String searchCourse = "NodeJS";

        if (courses.contains(searchCourse)) {
            System.out.println(searchCourse + " course is available.");
        } else {
            System.out.println(searchCourse + " course is not available.");
        }
    }
}