package com.userservice.UserService.error;

import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleUsernameNotFoundException(UsernameNotFoundException ex){
        ApiErrorResponse apiError = ApiErrorResponse.builder().error("Username not found"+ex.getLocalizedMessage())
                .statusCode(HttpStatus.NOT_FOUND).build();
        return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiErrorResponse> handleAuthenticationException(AuthenticationException ex){
        ApiErrorResponse apiError = ApiErrorResponse.builder().error("Authentication failed"+ex.getLocalizedMessage())
                .statusCode(HttpStatus.UNAUTHORIZED).build();
        return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiErrorResponse> handleJwtException(JwtException ex){
        ApiErrorResponse apiError = ApiErrorResponse.builder().error("Invalid JWT token"+ex.getLocalizedMessage())
                .statusCode(HttpStatus.UNAUTHORIZED).build();
        return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponse> handleAccessDeniedException(AccessDeniedException ex){
        ApiErrorResponse apiError = ApiErrorResponse.builder().error("Access denied; insufficient permissions"+ex.getLocalizedMessage())
                .statusCode(HttpStatus.FORBIDDEN).build();
        return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleOtherException(Exception ex){
        ApiErrorResponse apiError = ApiErrorResponse.builder().error("An unexpected error occurred"+ex.getLocalizedMessage())
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR).build();
        return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
}
