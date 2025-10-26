package com.example.ejb.api;

import com.example.ejb.models.Beneficio;
import jakarta.ejb.Local;

import java.math.BigDecimal;
import java.util.List;

@Local
public interface BeneficioInternalService {

    Beneficio findById(Long id);
    
    List<Beneficio> findAll();
    
    Beneficio create(Beneficio b);
    
    Beneficio update(Beneficio b);
    
    void delete(Long id);
    
    Beneficio atualizarValorAtomicamente(Long id, BigDecimal novoValor);
    
    void transferirValor(Long origemId, Long destinoId, BigDecimal valor);
}