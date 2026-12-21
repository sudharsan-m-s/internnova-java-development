package studentmanagement.storage;

import studentmanagement.model.Student;
import java.util.ArrayList;

public interface DataStorage {

    void saveStudents(ArrayList<Student> students);

    ArrayList<Student> loadStudents();
}