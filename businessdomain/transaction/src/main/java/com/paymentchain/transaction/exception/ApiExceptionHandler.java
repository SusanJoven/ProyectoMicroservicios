/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.transaction.exception;

import com.paymentchain.transaction.common.StandarizedApiExceptionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *
 * @author susan
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    public ResponseEntity<?> handleBusinessRuleException(BusinessRuleException ex) {
        StandarizedApiExceptionResponse standariedApiExceptionResponse = new StandarizedApiExceptionResponse("BUSINESS", "Error de validacion", "1024", ex.getMessage());
        return ResponseEntity.status(ex.getHttpStatus()).body(standariedApiExceptionResponse);
    }
}
