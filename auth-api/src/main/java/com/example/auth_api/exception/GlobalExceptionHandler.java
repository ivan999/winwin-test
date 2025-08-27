package com.example.auth_api.exception;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.util.Map;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private ResponseEntity<?> getResponse(Exception e, HttpStatus status) {
        log.debug("Workflow exception!", e);
        return new ResponseEntity<>(Map.of("Message", e.getMessage()), status);
    }

    @ExceptionHandler(EmailAlreadyExists.class)
    public ResponseEntity<?> emailAlreadyExistsHandler(EmailAlreadyExists e) {
        return getResponse(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SecurityPrincipalClassException.class)
    public ResponseEntity<?> securityPrincipalClassHandler(SecurityPrincipalClassException e) {
        return getResponse(e, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({UsernameNotFoundException.class, UserNotFoundException.class})
    public ResponseEntity<?> usernameNotFoundHandler(RuntimeException e) {
        return getResponse(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> badCredentialsHandler(BadCredentialsException e) {
        return getResponse(e, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> accessDeniedHandler(AccessDeniedException e) {
        return getResponse(e, HttpStatus.FORBIDDEN);
    }

}
