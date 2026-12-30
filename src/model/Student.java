package model;

import java.util.Objects;

public class Student {
    private final int rollno;
    private final String name;
    private int mark;

    public Student(int rollno, String name, int mark) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (!name.trim().matches("[\\p{L} '\\-]+")) {
            throw new IllegalArgumentException("Name can only contain letters, spaces, apostrophes and hyphens");
        }
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark must be between 0 and 100");
        }
        this.rollno = rollno;
        this.name = name.trim();
        this.mark = mark;
    }

    public int getRollno(){
        return this.rollno;
    }

    public String getName(){
        return this.name;
    }

    public int getMark(){
        return this.mark;
    }

    @Override
    public String toString(){
//        return rollno + " " + name + " " + mark;
        return "{ rollno: " + rollno + ", name: " + name + ", mark: " + mark + "}";
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return  false;
        Student other = (Student) o;
        return  rollno == other.rollno;
    }

    @Override
    public int hashCode(){
        return Objects.hash(rollno);
    }
}
