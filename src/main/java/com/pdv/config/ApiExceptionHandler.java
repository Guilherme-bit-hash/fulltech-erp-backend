package com.pdv.config;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {

        // Se for login duplicado, devolve 409
        if (ex.getMessage() != null && ex.getMessage().toLowerCase().contains("login")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("erro", ex.getMessage()));
        }

        // Qualquer outra RuntimeException -> 400 (por enquanto)
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", ex.getMessage() == null ? "Erro" : ex.getMessage()));
    }
}
