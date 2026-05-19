package org.example;

import java.util.HashMap;
import java.util.Scanner;

import org.example.Service.Examination;
import org.example.Service.StudentService;

public class Main {

    

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       StudentService studentService = new StudentService();
        Examination examination = new Examination();
        HashMap<Integer,String> courses = new HashMap<>();
        courses.put(1, "Mathematics");
        courses.put(2, "Physics");
        courses.put(3, "Chemistry");
        
        while(true){

            System.out.println("1. Create Student");
            System.out.println("2. Create Exam");
            System.out.println("3. Attempt Exam");
            System.out.println("4. get Results");
            System.out.println("5. get max result in each course");
            System.out.println("6. get average result in each course");
            System.out.println("7. get pass percentage in each course");
            System.out.println("8. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice) {
                case 1:
                    System.out.println("Enter student name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter student ID:");
                    long studentId = scanner.nextLong();
                    scanner.nextLine(); 
                    System.out.println("Enter student department:");
                    String department = scanner.nextLine();
                    studentService.createStudent(name, studentId, department);
                    break;
                case 2:
                    examination.createExam();
                    break;
                case 3:
                    int courseId = scanner.nextInt();
                    scanner.nextLine();
                    examination.attemptExam(courseId);
                    break;
                case 4:
                    examination.getResults();
                    break;
                case 5:
                    System.out.println("Max result in each course:");
                    examination.getMaxResults().forEach((courseID, maxResult) -> 
                        System.out.println("Course: " + courses.get(courseID) + ", Max Result: " + maxResult)
                    );
                    break;
                case 6:
                    System.out.println("Average result in each course:");
                    examination.getAverageResults().forEach((courseID, averageResult) -> 
                        System.out.println("Course: " + courses.get(courseID) + ", Average Result: " + averageResult)
                    );
                    break;
                case 7:
                    System.out.println("Pass percentage in each course:");
                    examination.getPassPerccentage();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        }

    }
}