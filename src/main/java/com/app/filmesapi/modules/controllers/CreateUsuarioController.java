package com.app.filmesapi.modules.controllers;

import com.app.filmesapi.modules.entities.Usuario;
import com.app.filmesapi.modules.useCases.CreateUsuarioUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class CreateUsuarioController {

    @Autowired
    private CreateUsuarioUseCase createUsuarioUseCase;

    @PostMapping
    public ResponseEntity<UsuarioResponse> create(@Valid @RequestBody Usuario usuario) {
        try {
            Usuario novoUsuario = createUsuarioUseCase.execute(usuario);
            UsuarioResponse response = new UsuarioResponse("Usuário criado com sucesso", novoUsuario);
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            UsuarioResponse errorResponse = new UsuarioResponse("Erro ao criar usuário: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    private record UsuarioResponse(String mensagem, Usuario usuario) {
    }
}
