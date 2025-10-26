package com.example.backend.service;

import com.example.ejb.api.BeneficioRemoteService;
import com.example.ejb.models.Beneficio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BeneficioAdapterTest {
    @Mock
    private BeneficioRemoteService ejb;
    
    @InjectMocks
    private BeneficioAdapter adapter;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this).close();
    }

    @Test
    void get_ReturnsBeneficio_WhenIdExists() {
        Long id = 1L;
        Beneficio beneficio = Beneficio.builder()
            .id(id)
            .nome("Benefício Teste")
            .valor(BigDecimal.valueOf(1000))
            .build();
            
        when(ejb.findById(id)).thenReturn(beneficio);
        
        Beneficio result = adapter.get(id);
        assertEquals(beneficio, result);
        assertEquals(id, result.getId());
        assertEquals("Benefício Teste", result.getNome());
    }

    @Test
    void get_ReturnsNull_WhenIdDoesNotExist() {
        Long id = 2L;
        when(ejb.findById(id)).thenReturn(null);
        
        Beneficio result = adapter.get(id);
        assertNull(result);
    }

    @Test
    void list_ReturnsListOfBeneficios() {
        List<Beneficio> beneficios = List.of(
            Beneficio.builder().id(1L).nome("Benefício 1").build(),
            Beneficio.builder().id(2L).nome("Benefício 2").build()
        );
        when(ejb.findAll()).thenReturn(beneficios);
        
        List<Beneficio> result = adapter.list();
        assertEquals(beneficios, result);
        assertEquals(2, result.size());
    }

    @Test
    void create_ReturnsCreatedBeneficio() {
        Beneficio input = Beneficio.builder()
            .nome("Novo Benefício")
            .valor(BigDecimal.valueOf(1000))
            .build();
            
        Beneficio created = Beneficio.builder()
            .id(1L)
            .nome("Novo Benefício")
            .valor(BigDecimal.valueOf(1000))
            .build();
            
        when(ejb.create(input)).thenReturn(created);
        
        Beneficio result = adapter.create(input);
        assertEquals(created, result);
        assertEquals(1L, result.getId());
    }

    @Test
    void update_ReturnsUpdatedBeneficio() {
        Long id = 1L;
        Beneficio input = Beneficio.builder()
            .nome("Benefício Atualizado")
            .valor(BigDecimal.valueOf(2000))
            .build();
            
        Beneficio updated = Beneficio.builder()
            .id(id)
            .nome("Benefício Atualizado")
            .valor(BigDecimal.valueOf(2000))
            .build();
            
        when(ejb.update(input)).thenReturn(updated);
        
        Beneficio result = adapter.update(id, input);
        assertEquals(updated, result);
        verify(ejb).update(input);
    }

    @Test
    void delete_InvokesEjbDelete() {
        Long id = 1L;
        
        adapter.delete(id);
        verify(ejb).delete(id);
    }

    @Test
    void atualizarValor_ReturnsUpdatedBeneficio() {
        Long id = 1L;
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        Beneficio updated = Beneficio.builder()
            .id(id)
            .nome("Benefício")
            .valor(novoValor)
            .build();
            
        when(ejb.atualizarValorAtomicamente(id, novoValor)).thenReturn(updated);
        
        Beneficio result = adapter.atualizarValor(id, novoValor);
        assertEquals(updated, result);
        assertEquals(novoValor, result.getValor());
    }

    @Test
    void transferir_InvokesEjbTransferirValor() {
        Long origemId = 1L;
        Long destinoId = 2L;
        BigDecimal valor = BigDecimal.valueOf(500);
        
        adapter.transferir(origemId, destinoId, valor);
        verify(ejb).transferirValor(origemId, destinoId, valor);
    }
}