/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.paymentchain.transaction.controller;

import com.paymentchain.transaction.entities.Transaction;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.reactive.function.client.WebClient;
import com.paymentchain.transaction.repository.TransactionRepository;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author susan
 */
@RestController
@RequestMapping("/transaction")
public class TransactionRestController {
    
    @Autowired
    TransactionRepository transactionRepository;
    
//    private final WebClient.Builder webClientBuilder;
//
//    public TransactionRestController(WebClient.Builder webClientBuilder) {
//        this.webClientBuilder = webClientBuilder;
//    }
//    
   
    
    @GetMapping()
    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }
    
//    @GetMapping("/{id}")
//    public ResponseEntity<?> get(@PathVariable Long id) {
//        Optional<Customer> customer = transactionRepository.findById(id);
//        if(customer.isPresent()){
//            return new ResponseEntity<>(customer.get(), HttpStatus.OK);
//        }else{
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//        
//    }
     @GetMapping("/{id}")
    public Transaction get(@PathVariable(value = "id", required = true) Long id) {
        return transactionRepository.findById(id).get();
          
    }
    
     @GetMapping("/customer/transactions")
    public List<Transaction> get(@RequestParam(name = "ibanAccount") String ibanAccount) {
      return transactionRepository.findByIbanAccount(ibanAccount);      
    }
    
//    @PutMapping("/{id}")
//    public ResponseEntity<?> put(@PathVariable(value = "id", required = true) Long id, @RequestBody Transaction input) {
//        Transaction save = transactionRepository.save(input);
//        return ResponseEntity.ok(save);
//    }
    
     @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable(name = "id") long id, @RequestBody Transaction input) {
         Transaction find = transactionRepository.findById(id).get();   
        if(find != null){     
            find.setAccountIban(input.getAccountIban());
            find.setAmount(input.getAmount());
            find.setDescription(input.getDescription());
            find.setFee(input.getFee());
            find.setReference(input.getReference());
            find.setStatus(input.getStatus());
            find.setChannel(input.getChannel());
        }
        Transaction save = transactionRepository.save(find);
           return ResponseEntity.ok(save);
    }
    
    @PostMapping
    public ResponseEntity<?> post(@RequestBody Transaction input) {  
        input.setId(null);
        Transaction save = transactionRepository.save(input);
        return ResponseEntity.ok(save);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id", required = true) Long id) {
        Optional<Transaction> find = transactionRepository.findById(id);
        if(find.get() != null){
             transactionRepository.deleteById(id);
        }      
        return ResponseEntity.ok().build();
    }
    
//      @GetMapping("/full")
//    public Transaction getByCode(@RequestParam("code") String code) {
//        Transaction customer = transactionRepository.findByCode(code);
//        List<CustomerProduct> products = customer.getProducts();
//        products.forEach(x->{
//            x.setProductName(getProductName(x.getId()));
//        });
//        return customer;
//          
//    }
    
//      private String getProductName(long id) { 
//   
//        WebClient build = webClientBuilder.baseUrl("http://localhost:8082/product")
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .defaultUriVariables(Collections.singletonMap("url", "http://localhost:8082/product"))
//                .build();
//           Map<String, Object> response = build
//                    .get()
//                    .uri("/" + id)
//                    .retrieve()
//                    .bodyToMono(Map.class)
//                    .block();
//          
//            if (response == null || !response.containsKey("name")) {
//                return "Producto sin nombre";
//            }
//            
//            return response.get("name").toString();
//    }
      
      
    
}
