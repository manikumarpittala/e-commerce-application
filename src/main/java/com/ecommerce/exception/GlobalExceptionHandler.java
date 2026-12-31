package com.ecommerce.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	    // 404 (includes UserNotFoundException)
	    @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<ErrorResponse> notFound(ResourceNotFoundException ex, HttpServletRequest req) {
	        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
	    }

	    // 409 (includes EmailAlreadyExistsException, UserStatusAlreadySetException)
	    @ExceptionHandler(DuplicateResourceException.class)
	    public ResponseEntity<ErrorResponse> duplicate(DuplicateResourceException ex, HttpServletRequest req) {
	        return build(HttpStatus.CONFLICT, ex.getMessage(), req, null);
	    }

	    // 409: DB unique constraint (race condition safety net)
	    @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<ErrorResponse> dataIntegrity(DataIntegrityViolationException ex, HttpServletRequest req) {
	        log.warn("Data integrity violation", ex);
	        return build(HttpStatus.CONFLICT, "Data conflicts with existing records", req, null);
	    }

	    // 400: business rule
	    @ExceptionHandler(BadRequestException.class)
	    public ResponseEntity<ErrorResponse> badRequest(BadRequestException ex, HttpServletRequest req) {
	        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
	    }

	    // 400: @Valid failed
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
	        Map<String, String> fields = new LinkedHashMap<>();
	        ex.getBindingResult().getFieldErrors()
	                .forEach(e -> fields.putIfAbsent(e.getField(), e.getDefaultMessage()));
	        return build(HttpStatus.BAD_REQUEST, "Validation failed", req, fields);
	    }

	    // 400: broken JSON or invalid enum value
	    @ExceptionHandler(HttpMessageNotReadableException.class)
	    public ResponseEntity<ErrorResponse> unreadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
	        return build(HttpStatus.BAD_REQUEST, "Malformed or invalid request body", req, null);
	    }

	    // 400: bad path variable, e.g. /users/abc
	    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
	    public ResponseEntity<ErrorResponse> typeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest req) {
	        return build(HttpStatus.BAD_REQUEST, "Invalid value for '" + ex.getName() + "'", req, null);
	    }

	    // 405
	    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	    public ResponseEntity<ErrorResponse> methodNotAllowed(HttpRequestMethodNotSupportedException ex, HttpServletRequest req) {
	        return build(HttpStatus.METHOD_NOT_ALLOWED, ex.getMessage(), req, null);
	    }

	    // 401: wrong email or password
	    @ExceptionHandler(BadCredentialsException.class)
	    public ResponseEntity<ErrorResponse> badCredentials(BadCredentialsException ex, HttpServletRequest req) {
	        return build(HttpStatus.UNAUTHORIZED, "Invalid email or password", req, null);
	    }

	    // 401: account disabled
	    @ExceptionHandler(DisabledException.class)
	    public ResponseEntity<ErrorResponse> disabled(DisabledException ex, HttpServletRequest req) {
	        return build(HttpStatus.UNAUTHORIZED, "Account is disabled", req, null);
	    }

	    // 403: @PreAuthorize failed
	    @ExceptionHandler(AccessDeniedException.class)
	    public ResponseEntity<ErrorResponse> accessDenied(AccessDeniedException ex, HttpServletRequest req) {
	        return build(HttpStatus.FORBIDDEN, "You do not have permission to access this resource", req, null);
	    }

	    // 500: safety net
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponse> unexpected(Exception ex, HttpServletRequest req) {
	        log.error("Unexpected error on {}", req.getRequestURI(), ex);
	        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong", req, null);
	    }

	    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message,
	                                                HttpServletRequest req, Map<String, String> fields) {
	        ErrorResponse body = new ErrorResponse(status.value(), status.getReasonPhrase(),
	                message, req.getRequestURI(), fields, LocalDateTime.now());
	        return ResponseEntity.status(status).body(body);
	    }

	    public record ErrorResponse(
	            int status,
	            String error,
	            String message,
	            String path,
	            Map<String, String> fieldErrors,
	            LocalDateTime timestamp) {
	    }
	    
	    @ExceptionHandler(MissingServletRequestParameterException.class)
	    public ResponseEntity<ErrorResponse> missingParam(MissingServletRequestParameterException ex,
	                                                      HttpServletRequest req) {
	        return build(HttpStatus.BAD_REQUEST, "Missing parameter: " + ex.getParameterName(), req, null);
	    }
	}