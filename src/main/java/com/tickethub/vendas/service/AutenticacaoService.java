package com.tickethub.vendas.service;

import com.tickethub.vendas.model.Usuario;
import com.tickethub.vendas.repository.UsuarioRepositorio;
import org.aspectj.lang.annotation.SuppressAjWarnings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService  implements UserDetailsService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       return usuarioRepositorio.findByEmail(email)
               .orElseThrow(() -> new  UsernameNotFoundException("Usuário não encontardo com o e-mail: " + email));
    }

}
