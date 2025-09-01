package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.entities.Usuario;
import com.app.filmesapi.modules.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class ListFilmeFavoritoUseCase {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Set<Filme> execute(Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuário com ID " + usuarioId + " não encontrado");
        }
        return usuarioOpt.get().getFilmesFavoritos();
    }
}
