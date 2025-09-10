package com.exampleTestingv1.demo.service;

import com.exampleTestingv1.demo.models.Cuenta;
import com.exampleTestingv1.demo.repository.BancoRepository;
import com.exampleTestingv1.demo.repository.CuentaRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CuentaServiceTest {
    @Test
    void testRevisarSaldo() {
        //Aranqua
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);

        BancoRepository bancoRepository = mock(BancoRepository.class);
        //Cuando
        when(cuentaRepository.findById(20L)).thenReturn(
                Optional.of(new Cuenta(20L, "Roman", new java.math.BigDecimal("20")))
        );

        CuentaServiceImpl service = new CuentaServiceImpl(cuentaRepository, bancoRepository);

        //Asegura
        BigDecimal saldo = service.revisarSaldo(20L);

        assertEquals("20", saldo.toString());

        verify(cuentaRepository).findById(20L);

    }
}
