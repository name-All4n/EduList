package com.edulist.exercise_generator.controller;

import com.edulist.exercise_generator.model.ExerciseRequest;
import com.edulist.exercise_generator.model.ExerciseResponse;
import com.edulist.exercise_generator.service.AIExerciseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exercises")
public class ExerciseController {
    private final AIExerciseService service;

    public ExerciseController(AIExerciseService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<ExerciseResponse> generate(@RequestBody ExerciseRequest request) {
        ExerciseResponse response = service.generateExercises(request);
        return ResponseEntity.ok(response);
    }
}
