package com.sanchez.microservicios_exams.app.exams.models.dto;

import com.sanchez.microservicios_exams.app.exams.models.entity.Question;

import java.time.LocalDateTime;
import java.util.List;

public record ExamResponse(

        Long id,
        String name,
        List<Question> questions,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
