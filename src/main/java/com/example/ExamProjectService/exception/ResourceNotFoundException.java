package com.example.ExamProjectService.exception;

// Dans le package exception
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    // Le code d'erreur requis par le cahier des charges
    private final String errorCode = "40401";

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public String getErrorCode() {
        return errorCode;
    }
}
