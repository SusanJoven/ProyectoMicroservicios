/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.customer;


import com.paymentchain.customer.entities.Customer;
import com.paymentchain.customer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    // Si tienes una clase CustomerService, descomenta estas líneas:
    // @InjectMocks
    // private CustomerService customerService;

    @Test
    void testFindCustomerById() {
        // 1. Preparar el escenario (Mock)
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("Susan"); // Asegúrate de que tu entidad Customer tenga este campo
        
        // Simulamos que la base de datos devuelve este cliente
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        // 2. Ejecutar la acción (Aquí llamarías a tu servicio)
        Optional<Customer> result = customerRepository.findById(1L);

        // 3. Verificar resultados
        assertTrue(result.isPresent());
        assertEquals("Susan", result.get().getName());
        
        // Verificamos que el repositorio se llamó exactamente 1 vez
        verify(customerRepository, times(1)).findById(1L);
    }
}