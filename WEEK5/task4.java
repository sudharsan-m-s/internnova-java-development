import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class task4 {

    public static void main(String[] args) {

        String fileName = "students.txt";

        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write("Student ID: 101\n");
            writer.write("Student Name: Sudharsan\n");
            writer.write("Course: Computer Science\n");
            writer.write("Marks: 95\n");

            writer.close();

            System.out.println("Student records written successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        try {
            FileReader reader = new FileReader(fileName);
            BufferedReader br = new BufferedReader(reader);

            String line;

            System.out.println("\nStudent Records:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}