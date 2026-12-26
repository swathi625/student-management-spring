package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Register Student
    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) != null) {
            throw new IllegalArgumentException(
                "Student ID already exists!"
            );
        }

        repository.save(student);

        System.out.println("Student registered successfully!");
    }

    // View All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Search Student
    public Student searchStudent(int id) {
        Student student = repository.findById(id);

        if (student == null) {
            throw new IllegalArgumentException(
                "Student not found with ID: " + id
            );
        }

        return student;
    }

    // Update Student
    public void updateStudent(Student student) {

        validateStudent(student);

        boolean updated = repository.update(student);

        if (!updated) {
            throw new IllegalArgumentException(
                "Cannot update. Student ID not found!"
            );
        }

        System.out.println("Student updated successfully!");
    }

    // Delete Student
    public void deleteStudent(int id) {

        boolean deleted = repository.deleteById(id);

        if (!deleted) {
            throw new IllegalArgumentException(
                "Cannot delete. Student ID not found!"
            );
        }

        System.out.println("Student deleted successfully!");
    }

    // Validate Student Details
    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                "Student cannot be null!"
            );
        }

        if (student.getFullName() == null ||
            student.getFullName().trim().length() < 2) {

            throw new IllegalArgumentException(
                "Full name must contain at least 2 characters!"
            );
        }

        if (student.getEmail() == null ||
            !student.getEmail().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            )) {

            throw new IllegalArgumentException(
                "Invalid email address!"
            );
        }

        if (student.getCourse() == null ||
            student.getCourse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Course cannot be empty!"
            );
        }

        if (student.getAge() < 16 ||
            student.getAge() > 100) {

            throw new IllegalArgumentException(
                "Age must be between 16 and 100!"
            );
        }
    }
}