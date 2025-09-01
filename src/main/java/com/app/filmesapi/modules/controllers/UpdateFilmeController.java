package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.UpdateFilmeUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/filmes")
public class UpdateFilmeController {

    @Autowired
    private UpdateFilmeUseCase updateFilmeUseCase;

    @PutMapping("/{id}")
    public ResponseEntity<FilmeResponse> update(@PathVariable Long id, @Valid @RequestBody Filme filme) {
        try {
            Filme filmeAtualizado = updateFilmeUseCase.execute(id, filme);
            FilmeResponse response = new FilmeResponse("Filme atualizado com sucesso", filmeAtualizado);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao atualizar filme: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao atualizar filme: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, Filme filme) {
    }
}