package com.welntern.sms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a student record with encapsulated academic fields.
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String name;
    private int age;
    private double grade;
    private List<String> subjects;

    public Student(String id, String name, int age, double grade, List<String> subjects) {
        this.id = Objects.requireNonNull(id, "ID cannot be null").trim();
        setName(name);
        setAge(age);
        setGrade(grade);
        setSubjects(subjects);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 0.0 || grade > 100.0) {
            throw new IllegalArgumentException("Grade/percentage must be between 0 and 100.");
        }
        this.grade = grade;
    }

    public List<String> getSubjects() {
        return Collections.unmodifiableList(subjects);
    }

    public void setSubjects(List<String> subjects) {
        if (subjects == null || subjects.isEmpty()) {
            throw new IllegalArgumentException("At least one subject is required.");
        }
        List<String> cleaned = new ArrayList<>();
        for (String sub : subjects) {
            if (sub != null && !sub.isBlank()) {
                cleaned.add(sub.trim());
            }
        }
        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("Subjects cannot all be blank.");
        }
        this.subjects = cleaned;
    }
}