package com.site.librarymanagementsystem.exception;

import com.site.librarymanagementsystem.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> bookNotFoundException(
            BookNotFoundException ex,HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
                request.getRequestURI(),ex.getMessage(),
                HttpStatus.NO_CONTENT, new Date()
        );
        return ResponseEntity.badRequest()
                .body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> methodArgumentNotValidException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
                request.getRequestURI(),ex.getMessage(),
                HttpStatus.BAD_REQUEST, new Date()
        );
        return ResponseEntity.badRequest()
                .body(error);
    }
}
