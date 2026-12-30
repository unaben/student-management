import exception.StudentNotFoundException;
import model.Student;
import repository.InMemoryStudentRepository;
import repository.StudentRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentRepository repo = new InMemoryStudentRepository();
        boolean running = true;

        while (running) {
            try {
                System.out.println();
                System.out.println("1. Add student");
                System.out.println("2. List all students");
                System.out.println("3. Remove a student");
                System.out.println("4. Show the top scorer");
                System.out.println("5. Show the average mark");
                System.out.println("6. Show students above a given mark");
                System.out.println("7. List students sorted by mark, highest first.");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter roll number: ");
                        int rollno = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter mark: ");
                        int mark = Integer.parseInt(scanner.nextLine());

                        repo.add(new Student(rollno, name, mark));
                        System.out.println("New student added successfully! ");
                    }

                    case 2 -> System.out.println(repo.findAll());
                    case 3 -> {
                        System.out.print("Enter a student rollno: ");
                        int rollno = Integer.parseInt(scanner.nextLine());
                        repo.remove(rollno);
                        System.out.println("Student with rollno " + rollno + " removed successfully");
                    }
                    case 4 -> repo.findAll().stream()
                            .max(Comparator.comparingInt(Student::getMark))
                            .ifPresentOrElse(
                                    s -> System.out.println("Top scorer: " + s),
                                    () -> System.out.println("No students yet.")
                            );
                    case 5 -> repo.findAll().stream()
                            .mapToInt(Student::getMark).average()
                            .ifPresentOrElse(
                                    avg -> System.out.printf("Average mark: %.2f%n", avg),
                                    () -> System.out.println("No students yet.")
                            );
                    case 6 -> {
                        System.out.print("Show students above a particular mark: ");
                        int threshold = Integer.parseInt(scanner.nextLine());

                        List<Student> above = repo.findAll().stream()
                                .filter(s -> s.getMark() > threshold)
                                .toList();

                        if (above.isEmpty()) {
                            System.out.println("No students above " + threshold);
                        } else {
                            above.forEach(System.out::println);
                        }
                    }
                    case 7 -> {
                        List<Student> result = repo.findAll().stream()
                                .sorted(Comparator.comparingInt(Student::getMark).reversed())
                                .toList();

                        if (result.isEmpty()) {
                            System.out.println("No result found");
                        } else {
                            result.forEach(System.out::println);
                        }
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (IllegalArgumentException | StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }

        }
        scanner.close();
    }
}