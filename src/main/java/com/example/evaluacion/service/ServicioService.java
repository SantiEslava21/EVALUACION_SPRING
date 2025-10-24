package com.example.evaluacion.service;

import com.example.evaluacion.model.Servicio;
import java.util.List;
import java.util.Optional;

public interface ServicioService {
    List<Servicio> listarTodos();
    Optional<Servicio> buscarPorId(Integer id);
    void guardar(Servicio servicio);
    void eliminar(Integer id);
}
