package com.rpdo.cadastro_usuario.business;

import org.springframework.stereotype.Service;

import com.rpdo.cadastro_usuario.infrastructure.entitys.Usuario;
import com.rpdo.cadastro_usuario.infrastructure.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void salvarUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
    }
    
    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("Email não encontrado"));
    }   

    public void deletarUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        Usuario usuarioEntity = usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Usuario usuarioAtualizado = Usuario.builder()
            .id(usuarioEntity.getId())
            .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
            .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
            .build();
        usuarioRepository.saveAndFlush(usuarioAtualizado);
    }

}
