package com.exampleTestingv1.demo.controller;


import com.exampleTestingv1.demo.models.Cuenta;
import com.exampleTestingv1.demo.service.CuentaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(MockitoExtension.class)

public class CuentaControllerTest {
    private MockMvc mockMvc;

    @InjectMocks
    private CuentaController cuentaController;

    @Mock
    private CuentaService cuentaService;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(cuentaController).build();
    }
    @Disabled
        //@Test
    void obtenerCuentaPorIdCuentaExisteRetorna200() throws Exception{
        //Aranque
        Long id = 1L;
        Cuenta cuenta = new Cuenta();
        cuenta.setId(id);
        cuenta.setSaldo(new BigDecimal("1000"));

        //Cuando
        when(cuentaService.findById(id)).thenReturn(Optional.of(cuenta));

        //Asegurar
        mockMvc.perform(
                        MockMvcRequestBuilders.get("/api/v1/cuentas/{id}", id)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.saldo").value("1000"));
    }
}
