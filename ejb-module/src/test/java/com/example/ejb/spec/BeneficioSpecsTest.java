package com.example.ejb.spec;

import com.example.ejb.models.Beneficio;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BeneficioSpecsTest {

    @Test
    void valorPositivo_ShouldReturnTrueForPositiveValue() {
        assertTrue(BeneficioSpecs.valorPositivo().isValid(BigDecimal.ONE));
        assertTrue(BeneficioSpecs.valorPositivo().isValid(new BigDecimal("0.01")));
    }

    @Test
    void valorPositivo_ShouldReturnFalseForZeroOrNegativeValue() {
        assertFalse(BeneficioSpecs.valorPositivo().isValid(BigDecimal.ZERO));
        assertFalse(BeneficioSpecs.valorPositivo().isValid(BigDecimal.valueOf(-1)));
        assertFalse(BeneficioSpecs.valorPositivo().isValid(null));
    }

    @Test
    void origemDestinoDiferentes_ShouldReturnTrueForDifferentIds() {
        assertTrue(BeneficioSpecs.origemDestinoDiferentes().isValid(new Long[]{1L, 2L}));
    }

    @Test
    void origemDestinoDiferentes_ShouldReturnFalseForSameIds() {
        assertFalse(BeneficioSpecs.origemDestinoDiferentes().isValid(new Long[]{1L, 1L}));
    }

    @Test
    void origemDestinoDiferentes_ShouldReturnFalseForInvalidInput() {
        assertFalse(BeneficioSpecs.origemDestinoDiferentes().isValid(null));
        assertFalse(BeneficioSpecs.origemDestinoDiferentes().isValid(new Long[]{1L}));
        assertFalse(BeneficioSpecs.origemDestinoDiferentes().isValid(new Long[]{null, 1L}));
        assertFalse(BeneficioSpecs.origemDestinoDiferentes().isValid(new Long[]{1L, null}));
    }

    @Test
    void ativo_ShouldReturnTrueForActiveBeneficio() {
        Beneficio beneficio = new Beneficio();
        beneficio.setAtivo(true);
        assertTrue(BeneficioSpecs.ativo().isValid(beneficio));
        
        Beneficio beneficioDefault = new Beneficio();
        assertTrue(BeneficioSpecs.ativo().isValid(beneficioDefault));
    }

    @Test
    void ativo_ShouldReturnFalseForInactiveBeneficio() {
        Beneficio beneficio = new Beneficio();
        beneficio.setAtivo(false);
        assertFalse(BeneficioSpecs.ativo().isValid(beneficio));
    }

    @Test
    void ativo_ShouldReturnFalseForNullBeneficio() {
        assertFalse(BeneficioSpecs.ativo().isValid(null));
    }

    @Test
    void saldoSuficiente_ShouldReturnTrueWhenBalanceIsEnough() {
        BigDecimal saldo = BigDecimal.valueOf(1000);
        BigDecimal valor = BigDecimal.valueOf(500);
        
        BeneficioSpecs.OperacaoFinanceira operacao = new BeneficioSpecs.OperacaoFinanceira(saldo, valor);
        assertTrue(BeneficioSpecs.saldoSuficiente().isValid(operacao));
        
        BeneficioSpecs.OperacaoFinanceira operacaoIgual = 
            new BeneficioSpecs.OperacaoFinanceira(BigDecimal.valueOf(500), BigDecimal.valueOf(500));
        assertTrue(BeneficioSpecs.saldoSuficiente().isValid(operacaoIgual));
    }

    @Test
    void saldoSuficiente_ShouldReturnFalseWhenBalanceIsInsufficient() {
        BigDecimal saldo = BigDecimal.valueOf(100);
        BigDecimal valor = BigDecimal.valueOf(500);
        
        BeneficioSpecs.OperacaoFinanceira operacao = new BeneficioSpecs.OperacaoFinanceira(saldo, valor);
        assertFalse(BeneficioSpecs.saldoSuficiente().isValid(operacao));
    }

    @Test
    void saldoSuficiente_ShouldReturnFalseForInvalidInput() {
        assertFalse(BeneficioSpecs.saldoSuficiente().isValid(null));
        assertFalse(BeneficioSpecs.saldoSuficiente().isValid(
            new BeneficioSpecs.OperacaoFinanceira(null, BigDecimal.ONE)));
        assertFalse(BeneficioSpecs.saldoSuficiente().isValid(
            new BeneficioSpecs.OperacaoFinanceira(BigDecimal.ONE, null)));
    }
}
