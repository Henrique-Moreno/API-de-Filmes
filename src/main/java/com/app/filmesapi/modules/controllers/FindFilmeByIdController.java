package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.FindFilmeByIdUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/filmes")
public class FindFilmeByIdController {

    @Autowired
    private FindFilmeByIdUseCase findFilmeByIdUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<FilmeResponse> findById(@PathVariable Long id) {
        try {
            Filme filme = findFilmeByIdUseCase.execute(id);
            FilmeResponse response = new FilmeResponse("Filme encontrado com sucesso", filme);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao buscar filme: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao buscar filme: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, Filme filme) {
    }
}
