package com.tickethub.vendas.controller;

import com.tickethub.vendas.model.Usuario;
import com.tickethub.vendas.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registrar")
    public String registrar(@RequestBody Usuario usuario) {

        usuarioService.salvar(usuario);
        return "Usuário registrado com sucesso! Agora você já pode fazer login.";
    }
}
