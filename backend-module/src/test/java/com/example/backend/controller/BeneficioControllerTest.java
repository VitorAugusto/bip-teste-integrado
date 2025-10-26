package com.example.backend.controller;

import com.example.backend.service.BeneficioAdapter;
import com.example.ejb.models.Beneficio;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.http.ResponseEntity;
import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BeneficioControllerTest {
    @Mock
    private BeneficioAdapter adapter;
    
    @InjectMocks
    private BeneficioController controller;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this).close();
    }

    @Test
    void get_ReturnsBeneficio_WhenIdExists() {
        // Arrange
        Long id = 1L;
        Beneficio beneficio = new Beneficio();
        beneficio.setId(id);
        beneficio.setNome("Benefício Teste");
        
        when(adapter.get(id)).thenReturn(beneficio);
        
        // Act
        ResponseEntity<Beneficio> response = controller.get(id);
        
        // Assert
        assertEquals(beneficio, response.getBody());
        assertEquals(200, response.getStatusCode().value());
    }

    @Test
    void get_ReturnsNotFound_WhenIdDoesNotExist() {
        // Arrange
        Long id = 2L;
        when(adapter.get(id)).thenReturn(null);
        
        // Act
        ResponseEntity<Beneficio> response = controller.get(id);
        
        // Assert
        assertNull(response.getBody());
        assertEquals(404, response.getStatusCode().value());
    }

    @Test
    void list_ReturnsListOfBeneficios() {
        // Arrange
        List<Beneficio> beneficios = List.of(
            Beneficio.builder().id(1L).nome("Benefício 1").build(),
            Beneficio.builder().id(2L).nome("Benefício 2").build()
        );
        when(adapter.list()).thenReturn(beneficios);
        
        // Act
        List<Beneficio> result = controller.list();
        
        // Assert
        assertEquals(beneficios, result);
        assertEquals(2, result.size());
    }

    @Test
    void list_ReturnsEmptyList_WhenNoBeneficios() {
        // Arrange
        when(adapter.list()).thenReturn(Collections.emptyList());
        
        // Act
        List<Beneficio> result = controller.list();
        
        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void create_ReturnsCreatedBeneficio() {
        // Arrange
        Beneficio input = Beneficio.builder()
            .nome("Novo Benefício")
            .valor(BigDecimal.valueOf(1000))
            .build();
            
        Beneficio created = Beneficio.builder()
            .id(1L)
            .nome("Novo Benefício")
            .valor(BigDecimal.valueOf(1000))
            .build();
            
        when(adapter.create(input)).thenReturn(created);
        
        // Act
        Beneficio result = controller.create(input);
        
        // Assert
        assertEquals(created, result);
        assertEquals(1L, result.getId());
    }

    @Test
    void update_ReturnsUpdatedBeneficio() {
        // Arrange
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
            
        when(adapter.update(id, input)).thenReturn(updated);
        
        // Act
        Beneficio result = controller.update(id, input);
        
        // Assert
        assertEquals(updated, result);
        assertEquals("Benefício Atualizado", result.getNome());
    }

    @Test
    void delete_ReturnsNoContent() {
        // Arrange
        Long id = 1L;
        
        // Act
        ResponseEntity<Void> response = controller.delete(id);
        
        // Assert
        verify(adapter).delete(id);
        assertEquals(204, response.getStatusCode().value());
    }

    @Test
    void atualizarValor_ReturnsUpdatedBeneficio() {
        // Arrange
        Long id = 1L;
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        Beneficio updated = Beneficio.builder()
            .id(id)
            .nome("Benefício")
            .valor(novoValor)
            .build();
            
        when(adapter.atualizarValor(id, novoValor)).thenReturn(updated);
        
        // Act
        Beneficio result = controller.atualizarValor(id, novoValor);
        
        // Assert
        assertEquals(updated, result);
        assertEquals(novoValor, result.getValor());
    }

    @Test
    void transferir_ReturnsNoContent() {
        // Arrange
        Long origem = 1L;
        Long destino = 2L;
        BigDecimal valor = BigDecimal.valueOf(500);
        
        // Act
        ResponseEntity<Void> response = controller.transferir(origem, destino, valor);
        
        // Assert
        verify(adapter).transferir(origem, destino, valor);
        assertEquals(204, response.getStatusCode().value());
    }
}