/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.paymentchain.product.controller;

import com.paymentchain.product.business.transactions.BusinessTransaction;
import com.paymentchain.product.entities.Product;
import com.paymentchain.product.exception.BusinessRuleException;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.paymentchain.product.repository.ProductRepository;

/**
 *
 * @author susan
 */
@RestController
@RequestMapping("/product")
public class ProductRestController {
    
    @Autowired
    ProductRepository productRepository;
    
    @Autowired
    BusinessTransaction bt;
    
    @GetMapping()
    public ResponseEntity<List<Product>> findAll() {
        List<Product> lista = productRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Product>> get(@PathVariable(value = "id", required = true) Long id) {
       Optional<Product> findById = productRepository.findById(id);
       if(findById.isPresent()){
           return ResponseEntity.ok(findById);
       }else
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Product> put(@PathVariable(value = "id", required = true) Long id, @RequestBody Product input) {
         Product save = productRepository.save(input);
        return ResponseEntity.ok(save);            
    }
    
    @PostMapping
    public ResponseEntity<Product> post(@RequestBody Product input) throws BusinessRuleException {  
        Product save = bt.post(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable(value = "id", required = true) Long id) {
        Optional<Product> find = productRepository.findById(id);
        if(find.get() != null){
             productRepository.deleteById(id);
        }      
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
