package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Usuario;
import com.app.filmesapi.modules.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateUsuarioUseCase {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario execute(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}
