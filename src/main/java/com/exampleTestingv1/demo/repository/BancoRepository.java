package com.exampleTestingv1.demo.repository;

import com.exampleTestingv1.demo.models.Banco;
import java.util.List;
import java.util.Optional;

public interface BancoRepository {
    List<Banco> findAll();
    Optional<Banco> findById(Long id);
    void update(Banco banco);
}
