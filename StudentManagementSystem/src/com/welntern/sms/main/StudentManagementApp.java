package com.welntern.sms.main;

import com.welntern.sms.model.Student;
import com.welntern.sms.service.StudentManager;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class StudentManagementApp {
    private static final Path DATA_FILE = Path.of("students_data.txt");

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        try {
            manager.loadFromFile(DATA_FILE);
        } catch (IOException e) {
            System.out.println("Warning: could not load saved data - " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" -> handleAdd(scanner, manager);
                    case "2" -> manager.displayAll();
                    case "3" -> handleSearch(scanner, manager);
                    case "4" -> handleUpdate(scanner, manager);
                    case "5" -> handleDelete(scanner, manager);
                    case "6" -> System.out.printf("Class Average Grade: %.2f%n", manager.calculateAverage());
                    case "7" -> {
                        try {
                            manager.saveToFile(DATA_FILE);
                            System.out.println("Saved to " + DATA_FILE.toAbsolutePath());
                        } catch (IOException e) {
                            System.out.println("Save failed: " + e.getMessage());
                        }
                    }
                    case "0" -> {
                        try {
                            manager.saveToFile(DATA_FILE);
                        } catch (IOException e) {
                            System.out.println("Save on exit failed: " + e.getMessage());
                        }
                        running = false;
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student (ID or Name)");
        System.out.println("4. Update Student (Grade / Subjects)");
        System.out.println("5. Delete Student");
        System.out.println("6. Calculate Class Average");
        System.out.println("7. Save to File");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void handleAdd(Scanner scanner, StudentManager manager) {
        try {
            System.out.print("ID: ");
            String id = scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Grade (0-100): ");
            double grade = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Subjects (comma-separated): ");
            List<String> subjects = parseSubjects(scanner.nextLine());

            manager.addStudent(new Student(id, name, age, grade, subjects));
            System.out.println("Student added.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleSearch(Scanner scanner, StudentManager manager) {
        System.out.print("Enter ID or Name: ");
        List<Student> matches = manager.searchStudent(scanner.nextLine());
        if (matches.isEmpty()) {
            System.out.println("No matching student found.");
            return;
        }
        for (Student s : matches) {
            System.out.printf("ID: %s | Name: %s | Age: %d | Grade: %.2f | Subjects: %s%n",
                    s.getId(), s.getName(), s.getAge(), s.getGrade(), String.join(", ", s.getSubjects()));
        }
    }

    private static void handleUpdate(Scanner scanner, StudentManager manager) {
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine();
        System.out.print("New Grade (or blank to skip): ");
        String gradeInput = scanner.nextLine().trim();
        Double newGrade = gradeInput.isEmpty() ? null : Double.parseDouble(gradeInput);

        System.out.print("New Subjects comma-separated (or blank to skip): ");
        String subjInput = scanner.nextLine().trim();
        List<String> newSubjects = subjInput.isEmpty() ? null : parseSubjects(subjInput);

        try {
            if (manager.updateStudent(id, newGrade, newSubjects)) {
                System.out.println("Student updated.");
            } else {
                System.out.println("Student not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleDelete(Scanner scanner, StudentManager manager) {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();
        System.out.print("Confirm deletion (y/n): ");
        if (!scanner.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.println("Deletion cancelled.");
            return;
        }
        System.out.println(manager.deleteStudent(id) ? "Student deleted." : "Student not found.");
    }

    private static List<String> parseSubjects(String raw) {
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}