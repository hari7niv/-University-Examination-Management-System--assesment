package org.example.Model;

public class Examiner {
    
    private Long examinerId;
    private String name;
    private String department;

    public Examiner(Long examinerId, String name, String department) {
        this.examinerId = examinerId;
        this.name = name;
        this.department = department;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public Long getExaminerId() {
        return examinerId;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setExaminerId(Long examinerId) {
        this.examinerId = examinerId;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

}
