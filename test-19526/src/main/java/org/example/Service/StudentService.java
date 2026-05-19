package org.example.Service;

import java.util.ArrayList;
import java.util.List;

import org.example.Model.Student;

public class StudentService {
    List<Student> students = new ArrayList<>();
    public Student createStudent(String name, long studentId, String department) {
       Student student = new Student(name, studentId, department);
       students.add(student); 
       return student;

    }
}
