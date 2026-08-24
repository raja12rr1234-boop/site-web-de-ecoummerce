package com.ecommerce.project_backend_ecommerce.golbale_exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Excption_project extends ErrorResponseException {

    public Excption_project(String Message){
        super(
            HttpStatus.NOT_FOUND,
            ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND , Message),
            null
        );
    }
    
}
