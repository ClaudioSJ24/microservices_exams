package com.sanchez.microservicios_exams.app.exams.models.dto;

import com.sanchez.microservicios_exams.app.exams.models.entity.Question;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ExamRequest(
        @NotBlank
        String name,
        @NotEmpty(message = "The list cannot be empty")
        @Size(max = 2, message = "Maximum 2 questions")
        List<@Valid Question> questions
) {
}
