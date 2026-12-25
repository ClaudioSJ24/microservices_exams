package com.sanchez.microservicios_exams.app.exams.exceptions;

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super("The name " + message + " is already registered"); }
}

