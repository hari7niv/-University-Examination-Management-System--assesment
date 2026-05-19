package org.example.Service;

import java.util.HashMap;
import java.util.Scanner;


public class Examination {
    
    HashMap<String, String> questions = new HashMap<>();
    HashMap<Integer,Integer> resultsMap = new HashMap<>();
    HashMap<Integer, Integer> Average = new HashMap<>();
    HashMap<Integer,Integer> pass = new HashMap<>();
    
    int results;
    public void attemptExam(int courseId) {
        for(String question : questions.keySet()) {
            System.out.println(question);
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();
            if(answer.equals(questions.get(question))) {
                System.out.println("Correct!");
                results++;
            } else {
                System.out.println("Incorrect. The correct answer is: " + questions.get(question));
            }
        }
        resultsMap.put(courseId, Math.max(resultsMap.getOrDefault(courseId, 0), results));
        Average.put(courseId, (Average.getOrDefault(courseId, 0) + results) / 2);
        if(results>= questions.size()/2) {
            pass.put(courseId, pass.getOrDefault(courseId, 0) + 1);
        } 
        System.out.println("Exam completed. Your score is: " + results);
        results = 0;
    }
    public void createExam() {
        while(true){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the question (or type '-1' to finish):");
            String question = scanner.nextLine();
            if(question.equals("-1")) {
                break;
            }
            System.out.println("Answer for the question :");
            String answer = scanner.nextLine();
            questions.put(question, answer);
        }
        results = 0;
    }

    public int getResults() {
        return results;
    }

    public HashMap<Integer, Integer> getMaxResults() {
        return resultsMap;
    }

    public HashMap<Integer, Integer> getAverageResults() {
        return Average;
    }
    public void getPassPerccentage() {
        HashMap<Integer,String> courses = new HashMap<>();
        courses.put(1, "Mathematics");
        courses.put(2, "Physics");
        courses.put(3, "Chemistry");
        pass.forEach((courseId, passCount) -> {
            int totalAttempts = resultsMap.getOrDefault(courseId, 0);
            double percentage = totalAttempts > 0 ? (double) passCount / totalAttempts * 100 : 0;
            System.out.println("Course: " + courses.get(courseId) + ", Pass Percentage: " + percentage + "%");
        });
    }
}
