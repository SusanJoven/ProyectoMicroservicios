/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.customer.business.transactions;

import com.paymentchain.customer.entities.Customer;
import com.paymentchain.customer.entities.CustomerProduct;
import com.paymentchain.customer.exception.BusinessRuleException;
import com.paymentchain.customer.repository.CustomerRepository;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

/**
 *
 * @author susan
 */
@Service
public class BusinessTransaction {

    @Autowired
    @Qualifier("loadBalancedWebClientBuilder")
    private WebClient.Builder webClientBuilder;

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    CustomerRepository customerRepository;
    
      /**
     * Call Product Microservice , find a product by Id and return it name
     *
     * @param id of product to find
     * @return name of product if it was find
     */

    private String getProductName(long id) throws UnknownHostException {
        try {
            // 1. Obtener URL desde Eureka
            String productUrl = getServiceUrl("BUSINESSDOMAIN-PRODUCT");

            // 2. Fallback si Eureka no responde
            if (productUrl == null) {
                productUrl = "http://localhost:8082/product";
                System.out.println("⚠️ Usando fallback: " + productUrl);
            }

            System.out.println("✅ Usando URL: " + productUrl);

            // 3. ✅ USAR productUrl (NO la URL hardcodeada)
            WebClient build = webClientBuilder
                    .baseUrl(productUrl) // ← ¡AQUÍ SE USA productUrl!
                    .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .build();

            Map<String, Object> response = build
                    .get()
                    .uri("/" + id)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            
         return response.get("name").toString();

        } catch (WebClientResponseException ex) {
            if(ex.getStatusCode() == HttpStatus.NOT_FOUND){
                return "";
            }
            else{
                  System.err.println("❌ Error al obtener producto ID " + id + ": " + ex.getMessage());
           throw new UnknownHostException(ex.getMessage());
            }
                         
        }        
    }

    public Customer post(Customer input) throws BusinessRuleException, UnknownHostException {
        if(input.getProducts() != null){
            for(Iterator<CustomerProduct> it = input.getProducts().iterator(); it.hasNext();){
                CustomerProduct dto = it.next();
                String productName = getProductName(dto.getProductId());
                if(productName.isBlank()){
                  BusinessRuleException businessRuleException =  new BusinessRuleException("1025","Error validacion, producto con id "+dto.getProductId()+"no existe",HttpStatus.PRECONDITION_FAILED);
                  throw businessRuleException;
                }else{
                    dto.setCustomer(input);
                }
                    
            }
        }
        Customer save = customerRepository.save(input);
        return save;
    } 

    private List<?> getTransactions(String iban) {

        WebClient build = webClientBuilder.baseUrl("http://localhost:8083/transaction")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
        // Recibir como un array de Map y convertir a lista
        Map<String, Object>[] transactionsArray = build
                .method(HttpMethod.GET)
                .uri(uriBuilder -> uriBuilder
                .path("/customer/transactions")
                .queryParam("ibanAccount", iban)
                .build())
                .retrieve()
                .bodyToMono(Map[].class) // ← Array de Map
                .block();

        return transactionsArray != null ? Arrays.asList(transactionsArray) : Collections.emptyList();
    }

    private String getServiceUrl(String serviceName) {
        try {
            List<ServiceInstance> instances = discoveryClient.getInstances(serviceName);
            if (instances != null && !instances.isEmpty()) {
                ServiceInstance instance = instances.get(0);
                String url = instance.getUri().toString();
                System.out.println("✅ Servicio " + serviceName + " encontrado en: " + url);
                return url;
            } else {
                System.err.println("❌ No se encontraron instancias para: " + serviceName);
                return null;
            }
        } catch (Exception e) {
            System.err.println("❌ Error al obtener instancias de " + serviceName + ": " + e.getMessage());
            return null;
        }
    }

    public Customer getByCode(@RequestParam("code") String code) {
        Customer customer = customerRepository.findByCode(code);
        List<CustomerProduct> products = customer.getProducts();
        products.forEach(x -> {
            try {
                x.setProductName(getProductName(x.getId()));
            } catch (UnknownHostException ex) {
                Logger.getLogger(BusinessTransaction.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
//        List<?> transactions = getTransactions(customer.getIban());
//        customer.setTransactions(transactions);
        return customer;

    }

}
