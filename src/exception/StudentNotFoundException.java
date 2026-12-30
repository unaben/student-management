package exception;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException(int rollno){
        super("Student with roll number " + rollno + " not found");
    }
}
