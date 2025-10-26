package com.example.ejb.service;

import com.example.ejb.models.Beneficio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.LockModeType;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeneficioEjbServiceTest {

    @Mock
    private EntityManager em;

    @Mock
    private TypedQuery<Beneficio> query;

    @InjectMocks
    private BeneficioEjbService service;

    private Beneficio beneficio1;
    private Beneficio beneficio2;

    @BeforeEach
    void setUp() {
        beneficio1 = new Beneficio();
        beneficio1.setId(1L);
        beneficio1.setNome("Benefício 1");
        beneficio1.setValor(BigDecimal.valueOf(1000));
        beneficio1.setAtivo(true);

        beneficio2 = new Beneficio();
        beneficio2.setId(2L);
        beneficio2.setNome("Benefício 2");
        beneficio2.setValor(BigDecimal.valueOf(500));
        beneficio2.setAtivo(true);
    }

    @Test
    void findById_ShouldReturnBeneficioWhenFound() {
        when(em.find(Beneficio.class, 1L)).thenReturn(beneficio1);

        Beneficio result = service.findById(1L);

        assertEquals(beneficio1, result);
        verify(em).find(Beneficio.class, 1L);
    }

    @Test
    void findById_ShouldReturnNullWhenNotFound() {
        when(em.find(Beneficio.class, 99L)).thenReturn(null);

        Beneficio result = service.findById(99L);

        assertNull(result);
        verify(em).find(Beneficio.class, 99L);
    }

    @Test
    void findAll_ShouldReturnAllBeneficios() {
        List<Beneficio> beneficios = Arrays.asList(beneficio1, beneficio2);
        
        when(em.createQuery("select b from Beneficio b", Beneficio.class)).thenReturn(query);
        when(query.getResultList()).thenReturn(beneficios);

        List<Beneficio> result = service.findAll();

        assertEquals(2, result.size());
        assertEquals(beneficios, result);
    }

    @Test
    void create_ShouldPersistAndReturnBeneficio() {
        Beneficio newBeneficio = new Beneficio();
        newBeneficio.setNome("Novo Benefício");
        newBeneficio.setValor(BigDecimal.valueOf(800));

        doNothing().when(em).persist(newBeneficio);

        Beneficio result = service.create(newBeneficio);

        assertEquals(newBeneficio, result);
        verify(em).persist(newBeneficio);
    }

    @Test
    void update_ShouldMergeAndReturnBeneficio() {
        Beneficio updatedBeneficio = new Beneficio();
        updatedBeneficio.setId(1L);
        updatedBeneficio.setNome("Benefício Atualizado");
        updatedBeneficio.setValor(BigDecimal.valueOf(1200));

        when(em.merge(updatedBeneficio)).thenReturn(updatedBeneficio);

        Beneficio result = service.update(updatedBeneficio);

        assertEquals(updatedBeneficio, result);
        verify(em).merge(updatedBeneficio);
    }

    @Test
    void delete_ShouldRemoveBeneficioWhenFound() {
        when(em.find(eq(Beneficio.class), eq(1L), any(LockModeType.class))).thenReturn(beneficio1);
        doNothing().when(em).remove(beneficio1);

        service.delete(1L);

        verify(em).find(eq(Beneficio.class), eq(1L), any(LockModeType.class));
        verify(em).remove(beneficio1);
    }

    @Test
    void delete_ShouldDoNothingWhenNotFound() {
        when(em.find(eq(Beneficio.class), eq(99L), any(LockModeType.class))).thenReturn(null);

        service.delete(99L);

        verify(em).find(eq(Beneficio.class), eq(99L), any(LockModeType.class));
        verify(em, never()).remove(any(Beneficio.class));
    }

    @Test
    void atualizarValorAtomicamente_ShouldUpdateValueWhenValid() {
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        when(em.find(eq(Beneficio.class), eq(1L), any(LockModeType.class))).thenReturn(beneficio1);

        Beneficio result = service.atualizarValorAtomicamente(1L, novoValor);

        assertEquals(novoValor, result.getValor());
        verify(em).find(eq(Beneficio.class), eq(1L), any(LockModeType.class));
    }

    @Test
    void atualizarValorAtomicamente_ShouldThrowExceptionWhenBeneficioNotFound() {
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        when(em.find(eq(Beneficio.class), eq(99L), any(LockModeType.class))).thenReturn(null);

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, 
            () -> service.atualizarValorAtomicamente(99L, novoValor));
            
        assertTrue(exception.getMessage().contains("não encontrado"));
    }

    @Test
    void atualizarValorAtomicamente_ShouldThrowExceptionWhenValueIsInvalid() {
        BigDecimal novoValor = BigDecimal.valueOf(-100);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> service.atualizarValorAtomicamente(1L, novoValor));
            
        assertTrue(exception.getMessage().contains("inválido"));
    }

    @Test
    void atualizarValorAtomicamente_ShouldThrowExceptionWhenBeneficioIsInactive() {
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        beneficio1.setAtivo(false);
        
        when(em.find(eq(Beneficio.class), eq(1L), any(LockModeType.class))).thenReturn(beneficio1);

        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> service.atualizarValorAtomicamente(1L, novoValor));
            
        assertTrue(exception.getMessage().contains("inativo"));
    }

    @Test
    void transferirValor_ShouldTransferValueWhenValid() {
        BigDecimal valor = BigDecimal.valueOf(200);
        BigDecimal saldoOriginalOrigem = beneficio1.getValor();
        BigDecimal saldoOriginalDestino = beneficio2.getValor();
        
        when(em.find(eq(Beneficio.class), eq(1L), any(LockModeType.class))).thenReturn(beneficio1);
        when(em.find(eq(Beneficio.class), eq(2L), any(LockModeType.class))).thenReturn(beneficio2);

        service.transferirValor(1L, 2L, valor);

        assertEquals(saldoOriginalOrigem.subtract(valor), beneficio1.getValor());
        assertEquals(saldoOriginalDestino.add(valor), beneficio2.getValor());
    }

    @Test
    void transferirValor_ShouldThrowExceptionWhenSameOriginAndDestination() {
        BigDecimal valor = BigDecimal.valueOf(200);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> service.transferirValor(1L, 1L, valor));
            
        assertTrue(exception.getMessage().contains("inválidos"));
    }

    @Test
    void transferirValor_ShouldThrowExceptionWhenInsufficientBalance() {
        BigDecimal valor = BigDecimal.valueOf(2000);
        
        when(em.find(eq(Beneficio.class), eq(1L), any(LockModeType.class))).thenReturn(beneficio1);
        when(em.find(eq(Beneficio.class), eq(2L), any(LockModeType.class))).thenReturn(beneficio2);

        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> service.transferirValor(1L, 2L, valor));
            
        assertTrue(exception.getMessage().contains("insuficiente"));
    }
}
