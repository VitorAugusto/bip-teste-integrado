package com.example.backend.controller;

import com.example.backend.service.BeneficioAdapter;
import com.example.ejb.models.Beneficio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BeneficioController.class)
class BeneficioControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BeneficioAdapter adapter;

    @Test
    void get_ShouldReturnBeneficioWhenExists() throws Exception {
        Beneficio beneficio = Beneficio.builder()
                .id(1L)
                .nome("Benefício Teste")
                .valor(BigDecimal.valueOf(1000))
                .ativo(true)
                .build();

        when(adapter.get(1L)).thenReturn(beneficio);

        mockMvc.perform(get("/v1/beneficios/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nome", is("Benefício Teste")))
                .andExpect(jsonPath("$.valor", is(1000)))
                .andExpect(jsonPath("$.ativo", is(true)));
    }

    @Test
    void get_ShouldReturnNotFoundWhenDoesNotExist() throws Exception {
        when(adapter.get(99L)).thenReturn(null);

        mockMvc.perform(get("/v1/beneficios/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void list_ShouldReturnAllBeneficios() throws Exception {
        List<Beneficio> beneficios = Arrays.asList(
                Beneficio.builder().id(1L).nome("Benefício 1").valor(BigDecimal.valueOf(1000)).build(),
                Beneficio.builder().id(2L).nome("Benefício 2").valor(BigDecimal.valueOf(500)).build()
        );

        when(adapter.list()).thenReturn(beneficios);

        mockMvc.perform(get("/v1/beneficios"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].nome", is("Benefício 1")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].nome", is("Benefício 2")));
    }

    @Test
    void create_ShouldReturnCreatedBeneficio() throws Exception {
        Beneficio input = Beneficio.builder()
                .nome("Novo Benefício")
                .valor(BigDecimal.valueOf(800))
                .build();

        Beneficio created = Beneficio.builder()
                .id(3L)
                .nome("Novo Benefício")
                .valor(BigDecimal.valueOf(800))
                .ativo(true)
                .build();

        when(adapter.create(any(Beneficio.class))).thenReturn(created);

        mockMvc.perform(post("/v1/beneficios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(3)))
                .andExpect(jsonPath("$.nome", is("Novo Benefício")))
                .andExpect(jsonPath("$.valor", is(800)))
                .andExpect(jsonPath("$.ativo", is(true)));
    }

    @Test
    void update_ShouldReturnUpdatedBeneficio() throws Exception {
        Beneficio input = Beneficio.builder()
                .nome("Benefício Atualizado")
                .valor(BigDecimal.valueOf(1200))
                .build();

        Beneficio updated = Beneficio.builder()
                .id(1L)
                .nome("Benefício Atualizado")
                .valor(BigDecimal.valueOf(1200))
                .ativo(true)
                .build();

        when(adapter.update(eq(1L), any(Beneficio.class))).thenReturn(updated);

        mockMvc.perform(put("/v1/beneficios/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nome", is("Benefício Atualizado")))
                .andExpect(jsonPath("$.valor", is(1200)));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {
        doNothing().when(adapter).delete(1L);

        mockMvc.perform(delete("/v1/beneficios/1"))
                .andExpect(status().isNoContent());

        verify(adapter).delete(1L);
    }

    @Test
    void atualizarValor_ShouldReturnUpdatedBeneficio() throws Exception {
        BigDecimal novoValor = BigDecimal.valueOf(1500);
        
        Beneficio updated = Beneficio.builder()
                .id(1L)
                .nome("Benefício")
                .valor(novoValor)
                .ativo(true)
                .build();

        when(adapter.atualizarValor(eq(1L), eq(novoValor))).thenReturn(updated);

        mockMvc.perform(put("/v1/beneficios/1/valor")
                .param("novoValor", "1500"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.valor", is(1500)));
    }

    @Test
    void transferir_ShouldReturnNoContent() throws Exception {
        doNothing().when(adapter).transferir(eq(1L), eq(2L), any(BigDecimal.class));

        mockMvc.perform(post("/v1/beneficios/1/transferir/2")
                .param("valor", "500"))
                .andExpect(status().isNoContent());

        verify(adapter).transferir(1L, 2L, new BigDecimal("500"));
    }
}
