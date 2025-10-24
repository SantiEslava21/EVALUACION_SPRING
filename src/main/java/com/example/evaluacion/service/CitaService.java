package com.example.evaluacion.service;

import com.example.evaluacion.model.Cita;
import java.util.List;
import java.util.Optional;

public interface CitaService {
    List<Cita> listarTodas();
    Optional<Cita> buscarPorId(Integer id);
    void guardar(Cita cita);
    void eliminar(Integer id);
}
