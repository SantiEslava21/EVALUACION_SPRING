package com.example.evaluacion.service;

import com.example.evaluacion.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listarTodos();
    Optional<Usuario> buscarPorId(Integer id);
    void guardar(Usuario usuario);
    void eliminar(Integer id);
}
