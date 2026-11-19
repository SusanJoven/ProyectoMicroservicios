/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.setups;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author susan
 */
public class AuthenticationFiltering extends AbstractGatewayFilterFactory<AuthenticationFiltering.Config> {

    private final WebClient.Builder webclientBuilder;

    public AuthenticationFiltering(WebClient.Builder webclientBuilder) {
        super(Config.class);
        this.webclientBuilder = webclientBuilder;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new OrderedGatewayFilter((exchange, chain) -> {
            // 1. Validar que el header exista
            if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing Authorization header");
            }
            String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
            String[] parts = authHeader.split(" ");
            
            // 2. Validar estructura Bearer
            if (parts.length != 2 || !"Bearer".equals(parts[0])) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bad Authorization structure");
            }    
             // 3. Llamar a TU microservicio Adapter (no al del tutorial)
            return webclientBuilder.build()
                    .get()
                    // 👇 Apuntamos a tu contenedor real y al endpoint que creamos
                    .uri("http://id-keycloakAdapter:8084/api/validar") 
                    // 👇 Le enviamos el header COMPLETO (con Bearer), porque tu adapter lo exige
                    .header(HttpHeaders.AUTHORIZATION, authHeader) 
                    .retrieve()
                    .toBodilessEntity() // Solo nos interesa saber si responde 200 OK
                    .flatMap(response -> {
                        // Si el adapter responde 2xx, el token es válido. Dejamos pasar.
                        return chain.filter(exchange);
                    })
                    .onErrorResume(error -> {
                        // Si el adapter devuelve 401 o hay error de red, bloqueamos.
                        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Token or Communication Error");
                    });
        }, 1);  
        }

    public static class Config {

    }
}
