/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.paymentchain.transaction.entities;

/**
 *
 * @author susan
 */
public enum Status {
     
    PENDIENTE(1, "01", "Pendiente"),
    LIQUIDADA(2, "02", "Liquidada"),
    RECHAZADA(3, "03", "Rechazada"),
    CANCELADA(4, "04", "Cancelada");
    
    private final int id;
    private final String code;
    private final String description;
    
    Status(int id, String code, String description) {
        this.id = id;
        this.code = code;
        this.description = description;
    }
    
    public int getId() {
        return id;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Busca un Status por su código numérico.
     */
    public static Status fromCode(String code) {
        for (Status status : Status.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Código de estado inválido: " + code);
    }
    
    /**
     * Busca un Status por su ID numérico.
     */
    public static Status fromId(int id) {
        for (Status status : Status.values()) {
            if (status.getId() == id) {
                return status;
            }
        }
        throw new IllegalArgumentException("ID de estado inválido: " + id);
    }
}
