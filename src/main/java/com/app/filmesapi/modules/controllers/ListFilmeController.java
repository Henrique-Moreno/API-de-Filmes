package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.ListFilmeUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
public class ListFilmeController {

    @Autowired
    private ListFilmeUseCase listFilmeUseCase;

    @GetMapping
    public ResponseEntity<FilmeResponse> listAll() {
        try {
            List<Filme> filmes = listFilmeUseCase.execute();
            FilmeResponse response = new FilmeResponse("Filmes listados com sucesso", filmes);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao listar filmes: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, List<Filme> filmes) {
    }
}
