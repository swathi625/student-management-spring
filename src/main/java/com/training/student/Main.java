package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service = context.getBean(StudentService.class);

            System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");

            // 1. Register three students
            System.out.println("\n--- Register Students ---");

            service.registerStudent(
                new Student(1, "Swathi", "swathi@gmail.com", "Java", 22)
            );

            service.registerStudent(
                new Student(2, "Krishna", "krishna@gmail.com", "Python", 21)
            );

            service.registerStudent(
                new Student(3, "Meghana", "meghana@gmail.com", "Angular", 23)
            );

            // 2. List all students
            System.out.println("\n--- All Students ---");

            service.getAllStudents().forEach(System.out::println);

            // 3. Search for an existing student
            System.out.println("\n--- Search Student ID 2 ---");

            System.out.println(service.searchStudent(2));

            // 4. Update student information
            System.out.println("\n--- Update Student ID 1 ---");

            service.updateStudent(
                new Student(1, "Swathi", "swathi@gmail.com", "Spring", 22)
            );

            System.out.println(service.searchStudent(1));

            // 5. Delete a student
            System.out.println("\n--- Delete Student ID 3 ---");

            service.deleteStudent(3);

            // 6. Display remaining students
            System.out.println("\n--- Remaining Students ---");

            service.getAllStudents().forEach(System.out::println);

            // 7. Test invalid student details
            System.out.println("\n--- Invalid Student Test ---");

            try {
                service.registerStudent(
                    new Student(4, "", "invalid-email", "", 10)
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }

            // 8. Test missing student ID
            System.out.println("\n--- Missing Student Test ---");

            try {
                service.searchStudent(99);
            } catch (IllegalArgumentException e) {
                System.out.println("Search Error: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Application Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}