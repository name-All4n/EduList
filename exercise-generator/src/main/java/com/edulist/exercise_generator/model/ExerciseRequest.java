package com.edulist.exercise_generator.model;

import lombok.Data;

@Data
public class ExerciseRequest {
    private String subject;
    private String topic;
    private String difficulty;
    private int quantity;

}
