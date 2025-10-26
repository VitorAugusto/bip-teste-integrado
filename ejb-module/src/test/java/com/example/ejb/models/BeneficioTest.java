package com.example.ejb.models;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BeneficioTest {

    @Test
    void builder_ShouldCreateBeneficioWithAllProperties() {
        Beneficio beneficio = Beneficio.builder()
                .id(1L)
                .nome("Benefício Teste")
                .descricao("Descrição do benefício")
                .valor(BigDecimal.valueOf(1000))
                .ativo(true)
                .version(1L)
                .build();

        assertEquals(1L, beneficio.getId());
        assertEquals("Benefício Teste", beneficio.getNome());
        assertEquals("Descrição do benefício", beneficio.getDescricao());
        assertEquals(BigDecimal.valueOf(1000), beneficio.getValor());
        assertTrue(beneficio.getAtivo());
        assertEquals(1L, beneficio.getVersion());
    }

    @Test
    void defaultValues_ShouldBeSetCorrectly() {
        Beneficio beneficio = Beneficio.builder()
                .nome("Benefício Teste")
                .valor(BigDecimal.valueOf(1000))
                .build();

        assertNull(beneficio.getId());
        assertNull(beneficio.getDescricao());
        assertTrue(beneficio.getAtivo());
        assertNull(beneficio.getVersion());
    }

    @Test
    void equalsAndHashCode_ShouldWorkBasedOnAllFields() {
        Beneficio beneficio1 = Beneficio.builder()
                .id(1L)
                .nome("Benefício")
                .valor(BigDecimal.valueOf(1000))
                .build();

        Beneficio beneficio2 = Beneficio.builder()
                .id(1L)
                .nome("Benefício")
                .valor(BigDecimal.valueOf(1000))
                .build();

        Beneficio beneficio3 = Beneficio.builder()
                .id(2L)
                .nome("Outro Benefício")
                .valor(BigDecimal.valueOf(500))
                .build();

        assertEquals(beneficio1, beneficio2);
        assertEquals(beneficio1.hashCode(), beneficio2.hashCode());
        assertNotEquals(beneficio1, beneficio3);
        assertNotEquals(beneficio1.hashCode(), beneficio3.hashCode());
    }

    @Test
    void settersAndGetters_ShouldWorkCorrectly() {
        Beneficio beneficio = new Beneficio();
        
        beneficio.setId(1L);
        beneficio.setNome("Benefício Teste");
        beneficio.setDescricao("Descrição do benefício");
        beneficio.setValor(BigDecimal.valueOf(1000));
        beneficio.setAtivo(true);
        beneficio.setVersion(1L);

        assertEquals(1L, beneficio.getId());
        assertEquals("Benefício Teste", beneficio.getNome());
        assertEquals("Descrição do benefício", beneficio.getDescricao());
        assertEquals(BigDecimal.valueOf(1000), beneficio.getValor());
        assertTrue(beneficio.getAtivo());
        assertEquals(1L, beneficio.getVersion());
    }

    @Test
    void toString_ShouldContainAllFields() {
        Beneficio beneficio = Beneficio.builder()
                .id(1L)
                .nome("Benefício Teste")
                .descricao("Descrição do benefício")
                .valor(BigDecimal.valueOf(1000))
                .ativo(true)
                .version(1L)
                .build();

        String toString = beneficio.toString();
        
        assertTrue(toString.contains("id=1"));
        assertTrue(toString.contains("nome=Benefício Teste"));
        assertTrue(toString.contains("descricao=Descrição do benefício"));
        assertTrue(toString.contains("valor=1000"));
        assertTrue(toString.contains("ativo=true"));
        assertTrue(toString.contains("version=1"));
    }
}
