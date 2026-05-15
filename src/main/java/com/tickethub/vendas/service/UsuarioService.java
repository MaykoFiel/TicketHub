package com.tickethub.vendas.service;

import com.tickethub.vendas.model.Usuario;
import com.tickethub.vendas.repository.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario salvar(Usuario usuario) {

        String senha = this.passwordEncoder.encode(usuario.getSenha());
        usuario.setSenha(senha);
    return usuarioRepositorio.save(usuario);
    }
}
