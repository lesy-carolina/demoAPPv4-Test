package com.exampleTestingv1.demo.service;

import com.exampleTestingv1.demo.models.Cuenta;
import java.math.BigDecimal;
import java.util.Optional;

public interface CuentaService {
    Optional<Cuenta> findById(Long id);


    BigDecimal revisarTransferencias(Long id);
    BigDecimal revisarSaldo(Long id);

    void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto, Long bancoId);
}
