package com.sanchez.microservicios_exams.app.exams.models.mappers;

import com.sanchez.microservicios_exams.app.exams.models.dto.ExamRequest;
import com.sanchez.microservicios_exams.app.exams.models.dto.ExamResponse;
import com.sanchez.microservicios_exams.app.exams.models.entity.Exam;
import com.sanchez.microservicios_exams.app.exams.models.entity.Question;

public final class MapperExam {

    public static ExamResponse toResponse(Exam exam){
        return new ExamResponse(
                exam.getId(),
                exam.getName(),
                exam.getQuestions(),
                exam.getCreatedAt(),
                exam.getUpdatedAt()

        );
    }

    public static Exam toEntity(ExamRequest request){

        Exam exam = new Exam(request.name());

        request.questions().stream()
                .map(question -> new Question(question.getText()))
                .forEach(exam::addQuestion);

        return exam;
    }
}
