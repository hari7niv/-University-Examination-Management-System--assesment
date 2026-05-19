package org.example.Model;

public class Course {
    private Long id;
    private String name;
    private Long examinerId;
    private Long studentId;

    public Course(Long id, String name, Long examinerId, Long studentId) {
        this.id = id;
        this.name = name;
        this.examinerId = examinerId;
        this.studentId = studentId;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Long getExaminerId() {
        return examinerId;
    }
    public Long getStudentId() {
        return studentId;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setExaminerId(Long examinerId) {
        this.examinerId = examinerId;
    }
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    

}
