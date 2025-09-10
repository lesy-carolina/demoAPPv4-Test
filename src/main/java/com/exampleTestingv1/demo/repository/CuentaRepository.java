package com.exampleTestingv1.demo.repository;



import com.exampleTestingv1.demo.models.Cuenta;

import java.util.List;
import java.util.Optional;

public interface CuentaRepository {
    List<Cuenta> findAll();
    Optional<Cuenta> findById(Long id);
    void update(Cuenta cuenta);

}
