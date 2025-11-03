package com.sms;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sms.config.AppConfig;
import com.sms.dao.StudentDAO;
import com.sms.model.Course;
import com.sms.model.Student;
import com.sms.service.FeeService;

public class MainApp {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentDAO studentDAO = context.getBean(StudentDAO.class);
        FeeService feeService = context.getBean(FeeService.class);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Online Student Management System ===");

        while (running) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Pay Fee");
            System.out.println("4. Refund Fee");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter course name: ");
                    String courseName = sc.nextLine();
                    System.out.print("Enter course duration: ");
                    String duration = sc.nextLine();
                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    Course course = new Course(courseName, duration);
                    Student student = new Student(name, course, balance);
                    studentDAO.saveStudent(student);
                    System.out.println("✅ Student added successfully!");
                    break;

                case 2:
                    List<Student> students = studentDAO.getAllStudents();
                    students.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Enter amount to pay: ");
                    double amount1 = sc.nextDouble();
                    feeService.payFee(id1, amount1);
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Enter amount to refund: ");
                    double amount2 = sc.nextDouble();
                    feeService.refundFee(id2, amount2);
                    break;

                case 5:
                    System.out.print("Enter student ID to delete: ");
                    int delId = sc.nextInt();
                    studentDAO.deleteStudent(delId);
                    System.out.println("✅ Student deleted.");
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        sc.close();
        context.close();
    }
}
