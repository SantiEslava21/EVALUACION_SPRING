package com.example.evaluacion.service;

import com.example.evaluacion.model.Profesional;
import java.util.List;
import java.util.Optional;

public interface ProfesionalService {
    List<Profesional> listarTodos();
    Optional<Profesional> buscarPorId(Integer id);
    void guardar(Profesional profesional);
    void eliminar(Integer id);
}
