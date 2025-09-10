package com.exampleTestingv1.demo.repository;

import com.exampleTestingv1.demo.models.Cuenta;
import org.springframework.stereotype.Repository;

import java.util.*;
@Repository
public class CuentaRepositoryMemoria implements CuentaRepository{

    private final Map<Long, Cuenta> cuentaMap = new HashMap<>();

    public CuentaRepositoryMemoria(){
        cuentaMap.put(1L, new Cuenta(1L, "pepe",  new java.math.BigDecimal("1000")));
        cuentaMap.put(2L, new Cuenta(2L, "maria",  new java.math.BigDecimal("500")));
    }

    @Override
    public List<Cuenta> findAll() {
        return new ArrayList<>(cuentaMap.values());
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return Optional.ofNullable(cuentaMap.get(id));
    }

    @Override
    public void update(Cuenta cuenta) {
        cuentaMap.put(cuenta.getId(), cuenta);
    }
}
