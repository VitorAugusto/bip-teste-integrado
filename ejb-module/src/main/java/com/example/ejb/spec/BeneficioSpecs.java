package com.example.ejb.spec;

import com.example.ejb.models.Beneficio;

import java.math.BigDecimal;
import java.util.Objects;

public final class BeneficioSpecs {

    private BeneficioSpecs() {
    }
    
    public static BusinessRule<BigDecimal> valorPositivo() { 
        return v -> v != null && v.signum() > 0; 
    }
    
    public static BusinessRule<Long[]> origemDestinoDiferentes() { 
        return ids -> ids != null && ids.length == 2 && 
                     ids[0] != null && ids[1] != null && 
                     !Objects.equals(ids[0], ids[1]); 
    }
    
    public static BusinessRule<Beneficio> ativo() { 
        return b -> b != null && !Boolean.FALSE.equals(b.getAtivo()); 
    }
    
    public static BusinessRule<OperacaoFinanceira> saldoSuficiente() { 
        return s -> s != null && s.origem() != null && 
                   s.valor() != null && 
                   s.origem().compareTo(s.valor()) >= 0; 
    }
    
    public record OperacaoFinanceira(BigDecimal origem, BigDecimal valor) {}
}