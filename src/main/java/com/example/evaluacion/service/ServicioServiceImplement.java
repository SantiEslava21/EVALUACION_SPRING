package com.example.evaluacion.service;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImplement implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepo;

    @Override
    public List<Servicio> listarTodos() {
        return servicioRepo.findAll();
    }

    @Override
    public Optional<Servicio> buscarPorId(Integer id) {
        return servicioRepo.findById(id);
    }

    @Override
    public void guardar(Servicio servicio) {
        servicioRepo.save(servicio);
    }

    @Override
    public void eliminar(Integer id) {
        servicioRepo.deleteById(id);
    }
}
