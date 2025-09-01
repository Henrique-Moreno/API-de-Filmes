package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.useCases.AddFilmeFavoritoUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class AddFilmeFavoritoController {

    @Autowired
    private AddFilmeFavoritoUseCase addFilmeFavoritoUseCase;

    @PostMapping("/{usuarioId}/favoritos/{filmeId}")
    public ResponseEntity<FilmeResponse> addFavorito(@PathVariable Long usuarioId, @PathVariable Long filmeId) {
        try {
            Filme filme = addFilmeFavoritoUseCase.execute(usuarioId, filmeId);
            FilmeResponse response = new FilmeResponse("Filme adicionado aos favoritos com sucesso", filme);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao adicionar filme aos favoritos: " + e.getMessage(), null);
            return ResponseEntity.status(404).body(errorResponse);
        } catch (Exception e) {
            FilmeResponse errorResponse = new FilmeResponse("Erro ao adicionar filme aos favoritos: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record FilmeResponse(String mensagem, Filme filme) {
    }
}
