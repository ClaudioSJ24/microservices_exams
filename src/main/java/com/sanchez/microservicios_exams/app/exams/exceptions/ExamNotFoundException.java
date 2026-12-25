package com.sanchez.microservicios_exams.app.exams.exceptions;

public class ExamNotFoundException extends RuntimeException{
    public ExamNotFoundException(Long id){
        super("There is no student with that ID.");
    }
}
