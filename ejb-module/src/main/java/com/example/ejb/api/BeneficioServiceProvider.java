package com.example.ejb.api;

import com.example.ejb.models.Beneficio;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

import java.math.BigDecimal;
import java.util.List;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class BeneficioServiceProvider implements BeneficioRemoteService {

    @EJB
    private BeneficioInternalService internal;

    @Override 
    public Beneficio findById(Long id) { 
        return internal.findById(id); 
    }
    
    @Override 
    public List<Beneficio> findAll() { 
        return internal.findAll(); 
    }
    
    @Override 
    public Beneficio create(Beneficio b) { 
        return internal.create(b); 
    }
    
    @Override 
    public Beneficio update(Beneficio b) { 
        return internal.update(b); 
    }
    
    @Override 
    public void delete(Long id) { 
        internal.delete(id); 
    }
    
    @Override 
    public Beneficio atualizarValorAtomicamente(Long id, BigDecimal v) { 
        return internal.atualizarValorAtomicamente(id, v); 
    }
    
    @Override 
    public void transferirValor(Long o, Long d, BigDecimal v) { 
        internal.transferirValor(o, d, v); 
    }
}