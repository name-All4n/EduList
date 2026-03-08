package com.edulist.exercise_generator.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ChoiceDTO(MessageDTO message) {
}
