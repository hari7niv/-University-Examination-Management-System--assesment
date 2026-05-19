package org.example.Model;

import java.util.HashMap;

public class QuestionSets {
    
    private Long questionSetId;
    private Long courseId;
    private Long examinerId;
    private HashMap<String, String> questions;

    public QuestionSets(Long questionSetId, Long courseId, Long examinerId, HashMap<String, String> questions) {
        this.questionSetId = questionSetId;
        this.courseId = courseId;
        this.examinerId = examinerId;
        this.questions = questions;
    }

}
