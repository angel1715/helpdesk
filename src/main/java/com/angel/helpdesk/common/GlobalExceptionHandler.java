package com.angel.helpdesk.common;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice                  // Atrapa errores de todos los controllers
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {  // Formato estándar

    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {      // Responde 404
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ProblemDetail conflict(ConflictException e) {      // Responde 409
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}