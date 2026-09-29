/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.paymentchain.customer.controller;

import com.paymentchain.customer.business.transactions.BusinessTransaction;
import com.paymentchain.customer.entities.Customer;
import com.paymentchain.customer.exception.BusinessRuleException;
import com.paymentchain.customer.repository.CustomerRepository;
import java.net.UnknownHostException;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


/**
 *
 * @author susan
 */
@RestController
@RequestMapping("/customer/V1")
public class CustomerRestController {
    
    @Autowired
    CustomerRepository customerRepository;
    
    @Autowired
    private Environment env;
   
    @Autowired
    BusinessTransaction bt;
    
    
    
//    private final WebClient.Builder webClientBuilder;
//

//    public CustomerRestController(WebClient.Builder webClientBuilder) {
//        this.webClientBuilder = webClientBuilder;
//    }
    
   
    
    @GetMapping()
    public ResponseEntity<?> findAll() {
        List<Customer> findAll = customerRepository.findAll();
        if(findAll.isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.status(HttpStatus.CREATED).body(findAll);
        }
            
    }
    
//    @GetMapping("/{id}")
//    public ResponseEntity<?> get(@PathVariable Long id) {
//        Optional<Customer> customer = customerRepository.findById(id);
//        if(customer.isPresent()){
//            return new ResponseEntity<>(customer.get(), HttpStatus.OK);
//        }else{
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//        
//    }
     @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable(value = "id", required = true) Long id) {
        Optional<Customer> findById = customerRepository.findById(id);
        if(findById.isPresent()){
            return ResponseEntity.ok(findById);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
          
    }
    @GetMapping("/check")
    public String check() {
        return "Hello your property value is: "+ env.getProperty("custom.activeprofileName");
          
    }
    
//    @PutMapping("/{id}")
//    public ResponseEntity<?> put(@PathVariable(value = "id", required = true) Long id, @RequestBody Customer input) {
//        Customer save = customerRepository.save(input);
//        return ResponseEntity.ok(save);
//    }
    
     @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable(name = "id") long id, @RequestBody Customer input) {
         Customer find = customerRepository.findById(id).get();   
        if(find != null){     
            find.setCode(input.getCode());
            find.setName(input.getName());
            find.setIban(input.getIban());
            find.setPhone(input.getPhone());
            find.setSurname(input.getSurname());
        }
        Customer save = customerRepository.save(find);
           return ResponseEntity.ok(save);
    }
    /*
    @PostMapping
    public ResponseEntity<?> post(@RequestBody Customer input) {  
        input.getProducts().forEach(x->x.setCustomer(input));
        input.setId(null);
        Customer save = customerRepository.save(input);
        return ResponseEntity.ok(save);
    }*/
    
      @PostMapping
    public ResponseEntity<?> post(@RequestBody Customer input) throws BusinessRuleException, UnknownHostException {  
        Customer post = bt.post(input);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id", required = true) Long id) {
        Optional<Customer> find = customerRepository.findById(id);
        if(find.get() != null){
             customerRepository.deleteById(id);
        }      
        return ResponseEntity.ok().build();
    }
    
      @GetMapping("/full")
    public Customer getByCode(@RequestParam("code") String code) {
        Customer customer = bt.getByCode(code);
      
        return customer;
          
    }
    // ✅ MÉTODO CORREGIDO - USANDO productUrl
  
//      private String getProductName(long id) { 
//           String productUrl = getServiceUrl("BUSINESSDOMAIN-PRODUCT");
//   
//        WebClient build = webClientBuilder.baseUrl("http://BUSINESSDOMAIN-PRODUCT/product")
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .defaultUriVariables(Collections.singletonMap("url", "http://BUSINESSDOMAIN-PRODUCT/product"))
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
       
      // ✅ Método para obtener la URL del servicio desde Eureka
    
    
}
