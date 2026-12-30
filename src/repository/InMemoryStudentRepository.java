package repository;

import exception.StudentNotFoundException;
import model.Student;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class InMemoryStudentRepository implements StudentRepository {
    /*
    Note: HashMap doesn't keep insertion order, so listing may look shuffled.
    Use new LinkedHashMap<>() instead if you want students listed in the order they were added.
      private final Map<Integer, Student> students = new HashMap<>();
 */

    private final Map<Integer, Student> students = new LinkedHashMap<>();

    @Override
    public void add(Student student) {
        if (students.containsKey(student.getRollno())) {
            throw new IllegalArgumentException(
                    "Student with roll number " + student.getRollno() + " already exist");
        }
        students.put(student.getRollno(), student);
    }

    @Override
    public Student findByRollNo(int rollno) {
        Student foundStudent = students.get(rollno);
        if (foundStudent == null) {
            throw new StudentNotFoundException(rollno);
        }
        return foundStudent;
    }

    @Override
    public void remove(int rollno) {
        if (students.remove(rollno) == null) {
            throw new StudentNotFoundException(rollno);
        }
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

}
