package com.example.enrollment.exception;

public class CourseFullException extends RuntimeException {
    public CourseFullException(String message) {
        super(message);
    }

    public CourseFullException(String message, Throwable cause) {
        super(message, cause);
    }
}
