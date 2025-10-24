package com.example.evaluacion.service;

import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImplement implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepo.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return usuarioRepo.findById(id);
    }

    @Override
    public void guardar(Usuario usuario) {
        usuarioRepo.save(usuario);
    }

    @Override
    public void eliminar(Integer id) {
        usuarioRepo.deleteById(id);
    }
}
