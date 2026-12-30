package repository;

import model.Student;

import java.util.List;

public interface StudentRepository {
    void add(Student student);

    Student findByRollNo(int rollno);

    void remove(int rollno);

    List<Student> findAll();
}
