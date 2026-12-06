package com.dasther.calendariotributario.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.dasther.calendariotributario.exception.person.PersonAlreadyExistsException;
import com.dasther.calendariotributario.exception.person.PersonNotFoundException;
import com.dasther.calendariotributario.model.dto.error.ApiProblemFactory;
import com.dasther.calendariotributario.model.dto.error.FieldErrorDetail;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    //TODO: Pendiente verificar almacenamiento de log
    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(PersonNotFoundException.class)
    public ProblemDetail handlePersonNotFound(PersonNotFoundException ex) {
        return ApiProblemFactory.create(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                "PERSON_NOT_FOUND");
    }

    @ExceptionHandler(PersonAlreadyExistsException.class)
    public ProblemDetail handlePersonAlreadyExists(
            PersonAlreadyExistsException ex) {

        return ApiProblemFactory.create(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                "PERSON_ALREADY_EXISTS");
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorDetail(
                        error.getField(),
                        error.getDefaultMessage()))
                .toList();

        var problem = ApiProblemFactory.create(
                HttpStatus.BAD_REQUEST,
                "Revisa los campos de la solicitud",
                "VALIDATION_ERROR");

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
                ex, problem, headers, status, request);
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpectedException(Exception ex) {

        //TODO: Verificar almacenamiento del log
        log.error("Error inesperado al procesar la solicitud", ex);

        return ApiProblemFactory.create(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocurrió un error inesperado. Intenta nuevamente.",
                "INTERNAL_ERROR");
    }
}