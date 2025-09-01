package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.RecommendFilmeByGeneroUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
public class RecommendFilmeByGeneroController {

    @Autowired
    private RecommendFilmeByGeneroUseCase recommendFilmeByGeneroUseCase;

    @GetMapping("/recomendar/{genero}")
    public ResponseEntity<FilmeResponse> recommend(@PathVariable String genero) {
        try {
            List<Filme> filmes = recommendFilmeByGeneroUseCase.execute(genero);
            FilmeResponse response = new FilmeResponse("Filmes recomendados com sucesso", filmes);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao recomendar filmes: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao recomendar filmes: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao recomendar filmes: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, List<Filme> filmes) {
    }
}