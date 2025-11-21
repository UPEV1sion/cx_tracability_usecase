package de.doubleslash.cx_traceability_usecase.exception;

import de.doubleslash.cx_traceability_usecase.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Global exception handler for all API endpoints.
 * Maps custom exceptions to appropriate HTTP status codes as defined in the OpenAPI specification.
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

   /**
    * Handles validation errors when request body is malformed or missing required fields (400).
    */
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleValidationException(final MethodArgumentNotValidException ex,
                                                                           final HttpServletRequest request) {

      final var validationErrors = ex.getBindingResult()
                                     .getFieldErrors()
                                     .stream()
                                     .map(error -> ErrorResponse.ValidationError.builder()
                                                                                .field(error.getField())
                                                                                .message(error.getDefaultMessage())
                                                                                .build())
                                     .toList();

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.BAD_REQUEST.value())
                                             .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                                             .message("Request body was malformed")
                                             .path(request.getRequestURI())
                                             .validationErrors(validationErrors)
                                             .build();

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
   }

   /**
    * Handles malformed JSON or unreadable request body (400).
    */
   @ExceptionHandler(HttpMessageNotReadableException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleHttpMessageNotReadable(final HttpMessageNotReadableException ex,
                                                                              final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.BAD_REQUEST.value())
                                             .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                                             .message("Request body was malformed")
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
   }

   /**
    * Handles authentication failures (401).
    */
   @ExceptionHandler(UnauthorizedException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleUnauthorizedException(final UnauthorizedException ex,
                                                                             final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.UNAUTHORIZED.value())
                                             .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                                             .message(ex.getMessage())
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
   }

   /**
    * Handles authorization failures (403).
    */
   @ExceptionHandler(ForbiddenException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleForbiddenException(final ForbiddenException ex,
                                                                          final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.FORBIDDEN.value())
                                             .error(HttpStatus.FORBIDDEN.getReasonPhrase())
                                             .message(ex.getMessage())
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
   }

   /**
    * Handles quality notification not found errors (404).
    */
   @ExceptionHandler(QualityNotificationNotFoundException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleNotificationNotFoundException(
         final QualityNotificationNotFoundException ex, final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.NOT_FOUND.value())
                                             .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                                             .message(ex.getMessage())
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
   }

   /**
    * Handles unsupported HTTP method errors (405).
    */
   @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleMethodNotAllowed(final HttpRequestMethodNotSupportedException ex,
                                                                        final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.METHOD_NOT_ALLOWED.value())
                                             .error(HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase())
                                             .message("Method not allowed")
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(errorResponse);
   }

   /**
    * Handles quality notification already exists errors (409).
    */
   @ExceptionHandler(QualityNotificationAlreadyExistsException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleNotificationAlreadyExistsException(
         final QualityNotificationAlreadyExistsException ex, final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.CONFLICT.value())
                                             .error(HttpStatus.CONFLICT.getReasonPhrase())
                                             .message(ex.getMessage())
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
   }

   /**
    * Handles semantic validation errors (422).
    * Used when request is syntactically correct but semantically invalid
    * (e.g., affected item not known, status cannot be changed).
    */
   @ExceptionHandler(QualityNotificationSemanticException.class)
   public ResponseEntity<@NonNull ErrorResponse> handleSemanticValidationException(
         final QualityNotificationSemanticException ex, final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(422)
                                             .error("Unprocessable Entity")
                                             .message(ex.getMessage())
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(422).body(errorResponse);
   }

   /**
    * Generic exception handler for any unhandled exceptions (500).
    */
   @ExceptionHandler(Exception.class)
   public ResponseEntity<@NonNull ErrorResponse> handleGenericException(final Exception ex,
                                                                        final HttpServletRequest request) {

      final var errorResponse = ErrorResponse.builder()
                                             .timestamp(LocalDateTime.now())
                                             .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                                             .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                                             .message("An unexpected error occurred")
                                             .path(request.getRequestURI())
                                             .build();

      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
   }
}

