package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.ListFilmeFavoritoUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/usuarios")
public class ListFilmeFavoritoController {

    @Autowired
    private ListFilmeFavoritoUseCase listFilmeFavoritoUseCase;

    @GetMapping("/{usuarioId}/favoritos")
    public ResponseEntity<FilmeResponse> listFavoritos(@PathVariable Long usuarioId) {
        try {
            Set<Filme> filmes = listFilmeFavoritoUseCase.execute(usuarioId);
            FilmeResponse response = new FilmeResponse("Filmes favoritos listados com sucesso", filmes);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao listar filmes favoritos: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao listar filmes favoritos: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, Set<Filme> filmes) {
    }
}
