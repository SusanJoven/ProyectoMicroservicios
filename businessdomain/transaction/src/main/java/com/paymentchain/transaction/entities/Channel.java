/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.paymentchain.transaction.entities;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 *
 * @author susan
 */
public enum Channel {
    
      WEB("WEB", "Web"),
    CAJERO("CAJERO", "Cajero Automático"),
    OFICINA("OFICINA", "Oficina");
    
    private final String code;
    private final String description;
    
    Channel(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    @JsonValue  // Para serializar correctamente a JSON
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Busca un Channel por su código.
     */
    public static Channel fromCode(String code) {
        for (Channel channel : Channel.values()) {
            if (channel.getCode().equalsIgnoreCase(code)) {
                return channel;
            }
        }
        throw new IllegalArgumentException("Código de canal inválido: " + code);
    }
}
