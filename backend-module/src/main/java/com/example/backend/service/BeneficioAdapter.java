package com.example.backend.service;

import com.example.ejb.api.BeneficioRemoteService;
import com.example.ejb.models.Beneficio;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BeneficioAdapter {

    private final BeneficioRemoteService service;

    public Beneficio get(Long id) { 
        log.debug("Buscando benefício com ID: {}", id);
        return service.findById(id);
    }
    
    public List<Beneficio> list() { 
        log.debug("Listando todos os benefícios");
        return service.findAll();
    }
    
    public Beneficio create(Beneficio b) { 
        log.debug("Criando novo benefício: {}", b);
        return service.create(b);
    }
    
    public Beneficio update(Long id, Beneficio b) { 
        log.debug("Atualizando benefício com ID {}: {}", id, b);
        b.setId(id);
        return service.update(b);
    }
    
    public void delete(Long id) { 
        log.debug("Removendo benefício com ID: {}", id);
        service.delete(id);
    }
    
    public Beneficio atualizarValor(Long id, BigDecimal novoValor) { 
        log.debug("Atualizando valor do benefício ID {} para {}", id, novoValor);
        return service.atualizarValorAtomicamente(id, novoValor);
    }
    
    public void transferir(Long origemId, Long destinoId, BigDecimal valor) { 
        log.debug("Transferindo {} do benefício {} para o benefício {}", valor, origemId, destinoId);
        service.transferirValor(origemId, destinoId, valor);
    }
}