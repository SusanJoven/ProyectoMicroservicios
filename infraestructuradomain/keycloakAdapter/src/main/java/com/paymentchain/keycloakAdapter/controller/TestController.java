package com.paymentchain.keycloakAdapter.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/validar")
    public String validarToken(@AuthenticationPrincipal Jwt jwt) {
        return "Token válido para el usuario: " + jwt.getClaimAsString("preferred_username");
    }
    
    // Un endpoint público para probar que no requiere token
    @GetMapping("/public/saludo")
    public String saludoPublico() {
        return "Hola, este endpoint es público y no requiere token.";
    }
}