package com.example.backend.controller;

import com.example.backend.service.BeneficioAdapter;
import com.example.ejb.models.Beneficio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/v1/beneficios")
@RequiredArgsConstructor
@Tag(name = "Benefícios", description = "API para gerenciamento de benefícios")
public class BeneficioController {

    private final BeneficioAdapter adapter;

    @Operation(summary = "Busca um benefício pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício encontrado",
            content = @Content(schema = @Schema(implementation = Beneficio.class))),
        @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Beneficio> get(
            @Parameter(description = "ID do benefício a ser buscado") @PathVariable Long id) {
        var b = adapter.get(id);
        return b == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    @Operation(summary = "Lista todos os benefícios")
    @ApiResponse(responseCode = "200", description = "Lista de benefícios",
        content = @Content(schema = @Schema(implementation = Beneficio.class)))
    @GetMapping
    public List<Beneficio> list() {
        return adapter.list();
    }

    @Operation(summary = "Cria um novo benefício")
    @ApiResponse(responseCode = "200", description = "Benefício criado",
        content = @Content(schema = @Schema(implementation = Beneficio.class)))
    @PostMapping
    public Beneficio create(@RequestBody Beneficio b) {
        return adapter.create(b);
    }

    @Operation(summary = "Atualiza um benefício existente")
    @ApiResponse(responseCode = "200", description = "Benefício atualizado",
        content = @Content(schema = @Schema(implementation = Beneficio.class)))
    @PutMapping("/{id}")
    public Beneficio update(
            @Parameter(description = "ID do benefício a ser atualizado") @PathVariable Long id,
            @RequestBody Beneficio b) {
        return adapter.update(id, b);
    }

    @Operation(summary = "Remove um benefício pelo ID")
    @ApiResponse(responseCode = "204", description = "Benefício removido com sucesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID do benefício a ser removido") @PathVariable Long id) {
        adapter.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Atualiza o valor de um benefício")
    @ApiResponse(responseCode = "200", description = "Benefício atualizado",
        content = @Content(schema = @Schema(implementation = Beneficio.class)))
    @PutMapping("/{id}/valor")
    public Beneficio atualizarValor(
            @Parameter(description = "ID do benefício a ser atualizado") @PathVariable Long id,
            @Parameter(description = "Novo valor do benefício") @RequestParam BigDecimal novoValor) {
        return adapter.atualizarValor(id, novoValor);
    }

    @Operation(summary = "Transfere valor entre benefícios")
    @ApiResponse(responseCode = "204", description = "Transferência realizada com sucesso")
    @PostMapping("/{origem}/transferir/{destino}")
    public ResponseEntity<Void> transferir(
            @Parameter(description = "ID do benefício de origem") @PathVariable("origem") Long origem,
            @Parameter(description = "ID do benefício de destino") @PathVariable("destino") Long destino,
            @Parameter(description = "Valor a ser transferido") @RequestParam BigDecimal valor) {
        adapter.transferir(origem, destino, valor);
        return ResponseEntity.noContent().build();
    }
}