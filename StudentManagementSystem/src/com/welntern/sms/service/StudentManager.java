package com.welntern.sms.service;

import com.welntern.sms.model.Student;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles CRUD operations, reporting, and file persistence for students.
 */
public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final Map<String, Student> indexById = new HashMap<>();

    public void addStudent(Student student) {
        String key = student.getId().toLowerCase();
        if (indexById.containsKey(key)) {
            throw new IllegalArgumentException("Student with ID '" + student.getId() + "' already exists.");
        }
        students.add(student);
        indexById.put(key, student);
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-8s %-30s%n", "ID", "Name", "Age", "Grade", "Subjects");
        System.out.println("-".repeat(78));
        for (Student s : students) {
            System.out.printf(
                    "%-10s %-20s %-5d %-8.2f %-30s%n",
                    s.getId(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    String.join(", ", s.getSubjects())
            );
        }
    }

    public List<Student> searchStudent(String query) {
        String q = query.trim().toLowerCase();
        List<Student> matches = new ArrayList<>();
        Student exactId = indexById.get(q);
        if (exactId != null) {
            matches.add(exactId);
            return matches;
        }
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(q)) {
                matches.add(s);
            }
        }
        return matches;
    }

    public boolean updateStudent(String id, Double newGrade, List<String> newSubjects) {
        Student student = indexById.get(id.trim().toLowerCase());
        if (student == null) {
            return false;
        }
        if (newGrade != null) {
            student.setGrade(newGrade);
        }
        if (newSubjects != null && !newSubjects.isEmpty()) {
            student.setSubjects(newSubjects);
        }
        return true;
    }

    public boolean deleteStudent(String id) {
        Student removed = indexById.remove(id.trim().toLowerCase());
        if (removed == null) {
            return false;
        }
        return students.remove(removed);
    }

    public double calculateAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return sum / students.size();
    }

    public void saveToFile(Path filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (Student s : students) {
                writer.write(
                        escape(s.getId()) + "|" +
                                escape(s.getName()) + "|" +
                                s.getAge() + "|" +
                                s.getGrade() + "|" +
                                escape(String.join(";", s.getSubjects()))
                );
                writer.newLine();
            }
        }
    }

    public void loadFromFile(Path filePath) throws IOException {
        if (!Files.exists(filePath)) {
            return;
        }
        students.clear();
        indexById.clear();
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length != 5) {
                    continue;
                }
                List<String> subjects = List.of(parts[4].split(";"));
                Student s = new Student(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        Double.parseDouble(parts[3]),
                        subjects
                );
                addStudent(s);
            }
        }
    }

    private String escape(String value) {
        return value.replace("|", "/");
    }
}