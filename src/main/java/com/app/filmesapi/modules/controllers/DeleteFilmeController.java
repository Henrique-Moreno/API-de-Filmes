package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.DeleteFilmeUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/filmes")
public class DeleteFilmeController {

    @Autowired
    private DeleteFilmeUseCase deleteFilmeUseCase;

    @DeleteMapping("/{id}")
    public ResponseEntity<FilmeResponse> delete(@PathVariable Long id) {
        try {
            Filme filmeDeletado = deleteFilmeUseCase.execute(id);
            FilmeResponse response = new FilmeResponse("Filme deletado com sucesso", filmeDeletado);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao deletar filme: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao deletar filme: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, Filme filme) {
    }
}