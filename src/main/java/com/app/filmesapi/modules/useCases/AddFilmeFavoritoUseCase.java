package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.entities.Usuario;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import com.app.filmesapi.modules.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddFilmeFavoritoUseCase {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private FilmeRepository filmeRepository;

    public Filme execute(Long usuarioId, Long filmeId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuário com ID " + usuarioId + " não encontrado");
        }

        Optional<Filme> filmeOpt = filmeRepository.findById(filmeId);
        if (filmeOpt.isEmpty()) {
            throw new RuntimeException("Filme com ID " + filmeId + " não encontrado");
        }

        Usuario usuario = usuarioOpt.get();
        Filme filme = filmeOpt.get();

        if (usuario.getFilmesFavoritos().contains(filme)) {
            throw new RuntimeException("Filme já está na lista de favoritos do usuário");
        }

        usuario.getFilmesFavoritos().add(filme);
        usuarioRepository.save(usuario);
        return filme;
    }
}
