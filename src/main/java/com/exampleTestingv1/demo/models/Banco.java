package com.exampleTestingv1.demo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Banco {
    private Long id;
    private String nombre;
    private BigDecimal totalTransferencia;
}
