package com.edulist.exercise_generator.service;

import com.edulist.exercise_generator.model.ExerciseRequest;
import com.edulist.exercise_generator.model.ExerciseResponse;
import com.edulist.exercise_generator.model.ResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AIExerciseService {
    private final WebClient webClient;

    @Value("${groq.api.key}")
    private String apiKey;

    public AIExerciseService(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://api.groq.com").build();
    }

    public ExerciseResponse generateExercises(ExerciseRequest request) {

        String prompt = """
                Crie %d exercícios de %s sobre %s.
                Nível de dificuldade: %s.
                Não inclua respostas.
                Apenas liste os exercícios numerados.
                """.formatted(
                request.getQuantity(),
                request.getSubject(),
                request.getTopic(),
                request.getDifficulty()
        );

        Map<String, Object> body = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                )
        );

        ResponseDTO response =  webClient.post()
                .uri("/openai/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(ResponseDTO.class)
                .block();

        String text = response.choices().get(0).message().content();
        return new ExerciseResponse(text);
    }

}
