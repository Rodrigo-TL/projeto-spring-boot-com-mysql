
package com.example.projetospringbootcommysql.service;

import com.example.projetospringbootcommysql.entity.UsuarioEntity;
import com.example.projetospringbootcommysql.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioEntity salvarUsuario(UsuarioEntity usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<UsuarioEntity> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public UsuarioEntity buscarUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario não encontrado"
                ));
    }

    public UsuarioEntity atualizarUsuario(Long id, UsuarioEntity usuarioAtualizado) {
        UsuarioEntity usuarioAtual = buscarUsuarioPorId(id);

        usuarioAtual.setNome(usuarioAtualizado.getNome());
        usuarioAtual.setEmail(usuarioAtualizado.getEmail());

        return usuarioRepository.save(usuarioAtual);
    }

    public void deletarUsuario(Long id) {
        UsuarioEntity usuario = buscarUsuarioPorId(id);
        usuarioRepository.delete(usuario);
    }
}