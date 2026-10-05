/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.product.business.transactions;

import com.paymentchain.product.entities.Product;
import com.paymentchain.product.exception.BusinessRuleException;
import com.paymentchain.product.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author susan
 */
@Service
public class BusinessTransaction {
    
    ProductRepository productRepository;
    
    public Product post(Product product) throws BusinessRuleException{
        if(product.getName().isBlank() || product.getCode().isBlank()){
            BusinessRuleException businessRuleException = new BusinessRuleException("1026","Error de validacion, producto con id "+product.getId()+" sin nombre o codido",HttpStatus.BAD_REQUEST);
            throw businessRuleException;
        }else{
            Product save = productRepository.save(product);
            return save;
        }
    }
}
