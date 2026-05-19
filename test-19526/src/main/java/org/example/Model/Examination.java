package org.example.Model;

public class Examination {
    
    private Long examId;
    private Long studentId;
    private Long questionSetId;
    private Long courseId;
    private String status;
    private Integer result;

    public Examination(Long examId, Long studentId, Long questionSetId, Long courseId, String status, Integer result) {
        this.examId = examId;
        this.studentId = studentId;
        this.questionSetId = questionSetId;
        this.courseId = courseId;
        this.status = status;
        this.result = result;
    }

    

    
}
