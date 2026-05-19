package org.example.Model;

public class Student {
    
    private String name;
    private long studentId;
    private String department;

    public Student(String name, long studentId, String department) {
        this.name = name;
        this.studentId = studentId;
        this.department = department;
    }

    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public long getStudentId() {
        return studentId;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

}
