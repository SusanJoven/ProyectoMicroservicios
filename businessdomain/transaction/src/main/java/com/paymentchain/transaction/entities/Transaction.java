/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.transaction.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author susan
 */
@Data
@Entity
public class Transaction {
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Id
    private Long id;
    private String reference;
    private String accountIban;
    private LocalDate date;
    private double amount;
    private double fee;
    private String description;
    @Enumerated(EnumType.STRING)
    private Status status;
    private Channel channel;
    
    
}
