package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.CreateFilmeUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/filmes")
public class CreateFilmeController {

    @Autowired
    private CreateFilmeUseCase createFilmeUseCase;

    @PostMapping
    public ResponseEntity<FilmeResponse> create(@Valid @RequestBody Filme filme) {
        try {
            Filme novoFilme = createFilmeUseCase.execute(filme);
            FilmeResponse response = new FilmeResponse("Filme criado com sucesso", novoFilme);
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao criar filme: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    // Classe interna para estruturar a resposta com mensagem e dados
    private record FilmeResponse(String mensagem, Filme filme) {
    }
}