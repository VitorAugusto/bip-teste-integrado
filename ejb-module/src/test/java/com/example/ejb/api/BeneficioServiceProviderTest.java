package com.example.ejb.api;

import com.example.ejb.models.Beneficio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeneficioServiceProviderTest {

    @Mock
    private BeneficioInternalService internalService;

    @InjectMocks
    private BeneficioServiceProvider serviceProvider;

    private Beneficio beneficio1;
    private Beneficio beneficio2;
    private List<Beneficio> beneficios;

    @BeforeEach
    void setUp() {
        beneficio1 = new Beneficio();
        beneficio1.setId(1L);
        beneficio1.setNome("Benefício 1");
        beneficio1.setValor(BigDecimal.valueOf(1000));

        beneficio2 = new Beneficio();
        beneficio2.setId(2L);
        beneficio2.setNome("Benefício 2");
        beneficio2.setValor(BigDecimal.valueOf(500));

        beneficios = Arrays.asList(beneficio1, beneficio2);
    }

    @Test
    void findById_ShouldDelegateToInternalService() {
        when(internalService.findById(1L)).thenReturn(beneficio1);
        when(internalService.findById(99L)).thenReturn(null);

        Beneficio result1 = serviceProvider.findById(1L);
        Beneficio result2 = serviceProvider.findById(99L);

        assertEquals(beneficio1, result1);
        assertNull(result2);
        verify(internalService).findById(1L);
        verify(internalService).findById(99L);
    }

    @Test
    void findAll_ShouldDelegateToInternalService() {
        when(internalService.findAll()).thenReturn(beneficios);

        List<Beneficio> result = serviceProvider.findAll();

        assertEquals(beneficios, result);
        verify(internalService).findAll();
    }

    @Test
    void create_ShouldDelegateToInternalService() {
        Beneficio newBeneficio = new Beneficio();
        newBeneficio.setNome("Novo Benefício");
        newBeneficio.setValor(BigDecimal.valueOf(800));

        when(internalService.create(newBeneficio)).thenReturn(newBeneficio);

        Beneficio result = serviceProvider.create(newBeneficio);

        assertEquals(newBeneficio, result);
        verify(internalService).create(newBeneficio);
    }

    @Test
    void update_ShouldDelegateToInternalService() {
        Beneficio updatedBeneficio = new Beneficio();
        updatedBeneficio.setId(1L);
        updatedBeneficio.setNome("Benefício Atualizado");
        updatedBeneficio.setValor(BigDecimal.valueOf(1200));

        when(internalService.update(updatedBeneficio)).thenReturn(updatedBeneficio);

        Beneficio result = serviceProvider.update(updatedBeneficio);

        assertEquals(updatedBeneficio, result);
        verify(internalService).update(updatedBeneficio);
    }

    @Test
    void delete_ShouldDelegateToInternalService() {
        doNothing().when(internalService).delete(1L);

        serviceProvider.delete(1L);

        verify(internalService).delete(1L);
    }

    @Test
    void atualizarValorAtomicamente_ShouldDelegateToInternalService() {
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        when(internalService.atualizarValorAtomicamente(1L, novoValor)).thenReturn(beneficio1);

        Beneficio result = serviceProvider.atualizarValorAtomicamente(1L, novoValor);

        assertEquals(beneficio1, result);
        verify(internalService).atualizarValorAtomicamente(1L, novoValor);
    }

    @Test
    void transferirValor_ShouldDelegateToInternalService() {
        BigDecimal valor = BigDecimal.valueOf(200);
        
        doNothing().when(internalService).transferirValor(1L, 2L, valor);

        serviceProvider.transferirValor(1L, 2L, valor);

        verify(internalService).transferirValor(1L, 2L, valor);
    }
}
