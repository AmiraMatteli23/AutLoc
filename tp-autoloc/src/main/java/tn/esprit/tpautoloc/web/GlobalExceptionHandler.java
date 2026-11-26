package tn.esprit.tpautoloc.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // -------------------------------------------------------------------------
    // Bean Validation (@Valid) — retourne un map champ -> message
    // -------------------------------------------------------------------------
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> erreurs = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            erreurs.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(erreurs);
    }

    // -------------------------------------------------------------------------
    // Ressource introuvable (404)
    // -------------------------------------------------------------------------
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        return buildErrorBody(HttpStatus.NOT_FOUND, "Not Found", ex.getMessage());
    }

    // -------------------------------------------------------------------------
    // Argument invalide / règle métier (400)
    // -------------------------------------------------------------------------
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return buildErrorBody(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage());
    }

    // -------------------------------------------------------------------------
    // État métier incohérent — ex. désaffectation sans agence (400)
    // -------------------------------------------------------------------------
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalState(IllegalStateException ex) {
        return buildErrorBody(HttpStatus.BAD_REQUEST, "Conflict", ex.getMessage());
    }

    // -------------------------------------------------------------------------
    // Helper partagé — évite la duplication de code (SonarLint)
    // -------------------------------------------------------------------------
    private static ResponseEntity<Map<String, Object>> buildErrorBody(
            HttpStatus status, String error, String message) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status",    status.value());
        body.put("error",     error);
        body.put("message",   message);
        return ResponseEntity.status(status).body(body);
    }
}
