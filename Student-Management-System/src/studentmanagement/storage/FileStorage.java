package studentmanagement.storage;

import studentmanagement.model.Student;
import java.io.*;
import java.util.ArrayList;

public class FileStorage implements DataStorage {

    private static final String FILE_NAME = "data/students.txt";

    @Override
    public void saveStudents(ArrayList<Student> students) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                writer.write(
                    s.getStudentId() + "," +
                    s.getName() + "," +
                    s.getAge() + "," +
                    s.getCourse() + "," +
                    s.getMarks()
                );

                writer.newLine();
            }

            System.out.println("Student records saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 5) {

                    try {
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];
                        int age = Integer.parseInt(data[2]);
                        String course = data[3];
                        double marks = Double.parseDouble(data[4]);

                        Student student = new Student(id, name, course, age, marks);

                        students.add(student);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid student record: " + line);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }

        return students;
    }
}