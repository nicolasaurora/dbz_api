package com.Program.demo.Exception;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.antlr.v4.runtime.atn.ErrorInfo;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> manejarGuerreroNoEncontrado(EntityNotFoundException e) {
        ErrorResponse respuesta = new ErrorResponse(
                e.getMessage(),
                HttpStatus.NOT_FOUND.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EntityExistsException.class)
    public ResponseEntity<ErrorResponse> manejarRazaNoExistente(EntityExistsException e) {
        ErrorResponse respuesta = new ErrorResponse(
                e.getMessage(),
                HttpStatus.NOT_FOUND.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarErrorEnum(HttpMessageNotReadableException e) {
        String mensaje = "Error en el formato del JSON";

        if (e.getMessage() != null && e.getMessage().contains("Raza")) {
            mensaje = "La raza ingresada no existe. Asegúrate de que sea una raza válida (Ej: SAIYAJIN, NAMEKIANO, HUMANO, etc.).";
        }

        ErrorResponse respuesta = new ErrorResponse(
                mensaje,
                HttpStatus.BAD_REQUEST.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> manejarErrorRequest(HttpRequestMethodNotSupportedException e) {
        String mensaje = String.format("El método " + e.getMethod() + " no es soportado para esta ruta. Métodos soportados: " + e.getSupportedHttpMethods());

        ErrorResponse respuesta = new ErrorResponse(
                mensaje,
                HttpStatus.METHOD_NOT_ALLOWED.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.METHOD_NOT_ALLOWED);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejoDeErrorGlobal(Exception e) {
        e.printStackTrace();

        String mensaje = "Ocurrió un error inesperado en el servidor de DBZ.";

        ErrorResponse respuesta = new ErrorResponse(
                mensaje,
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> manejoDeErrorDuplicateEntry(DataIntegrityViolationException e) {
        String mensaje = "Error: El nombre del guerrero ya existe, elige otro.";

        ErrorResponse respuesta = new ErrorResponse(
                mensaje,
                HttpStatus.CONFLICT.value()
        );

        return new ResponseEntity<>(respuesta, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidaciones(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {errores.put(error.getField(), error.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errores);
    }


}
