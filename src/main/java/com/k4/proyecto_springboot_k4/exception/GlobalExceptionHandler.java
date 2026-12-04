package com.k4.proyecto_springboot_k4.exception;

import com.k4.proyecto_springboot_k4.dto.response.ErrorResponse;
import jakarta.persistence.EntityNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> manejarNoEncontrado(
            EntityNotFoundException ex) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND, ex.getMessage(), "NOT_FOUND");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> manejarValidacion(
            MethodArgumentNotValidException ex) {

        String mensaje = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Error de validación");

        return construirRespuesta(
                HttpStatus.BAD_REQUEST, mensaje, "VALIDATION_ERROR");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarFormatoIncorrecto(
            HttpMessageNotReadableException ex) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "El formato de los datos enviados es incorrecto",
                "INVALID_REQUEST");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarGeneral(Exception ex) {

        return construirRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocurrió un error interno",
                "INTERNAL_ERROR");
    }

    private ResponseEntity<ErrorResponse> construirRespuesta(
            HttpStatus status, String mensaje, String codigo) {

        ErrorResponse respuesta = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                mensaje,
                codigo
        );

        return ResponseEntity.status(status).body(respuesta);
    }
}
