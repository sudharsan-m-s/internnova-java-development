package studentmanagement.service;

import studentmanagement.model.Student;
import studentmanagement.storage.DataStorage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;
    private HashMap<Integer, Student> studentMap;
    private DataStorage storage;

    public StudentManager(DataStorage storage) {

        this.storage = storage;
        this.students = storage.loadStudents();
        this.studentMap = new HashMap<>();

        for (Student student : students) {
            if (studentMap.containsKey(student.getStudentId())) {
                System.out.println("Duplicate ID skipped: " + student.getStudentId());
            } else {
                studentMap.put(student.getStudentId(), student);
            }
        }

        students.removeIf(student ->
            studentMap.get(student.getStudentId()) != student
        );
    }

    // Add Student
    public boolean addStudent(Student student) {

        if (studentMap.containsKey(student.getStudentId())) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);
        studentMap.put(student.getStudentId(), student);

        System.out.println("Student added successfully!");
        saveRecords();

        return true;
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n========== STUDENT RECORDS ==========");

        for (Student student : students) {
            student.displayDetails();
            System.out.println("-------------------------------------");
        }
    }

    // Search Student
    public Student searchStudent(int id) {

        return studentMap.get(id);
    }

    // Update Student
    public boolean updateStudent(int id, String name, int age,
                                 String course, double marks) {

        Student student = studentMap.get(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        System.out.println("Student updated successfully!");
        saveRecords();

        return true;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        Student student = studentMap.remove(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        students.remove(student);

        System.out.println("Student deleted successfully!");
        saveRecords();

        return true;
    }

    // Display Unique Courses
    public void displayUniqueCourses() {

        HashSet<String> courses = new HashSet<>();

        for (Student student : students) {
            courses.add(student.getCourse());
        }

        System.out.println("\n========== UNIQUE COURSES ==========");

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (String course : courses) {
            System.out.println(course);
        }
    }

    // Sort Students by Marks
    public void sortStudentsByMarks() {

        if (students.isEmpty()) {
            System.out.println("No records to sort.");
            return;
        }

        ArrayList<Student> sortedStudents = new ArrayList<>(students);

        Collections.sort(sortedStudents,
            Comparator.comparingDouble(Student::getMarks).reversed());

        System.out.println("\n========== STUDENTS BY MARKS ==========");

        for (Student student : sortedStudents) {
            student.displayDetails();
            System.out.println("---------------------------------------");
        }
    }

    // Save Records
    public void saveRecords() {
        storage.saveStudents(students);
    }

    // Get Student List
    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }
}