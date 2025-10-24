package com.example.evaluacion.service;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImplement implements CitaService {

    @Autowired
    private CitaRepository citaRepo;

    @Override
    public List<Cita> listarTodas() {
        return citaRepo.findAll();
    }

    @Override
    public Optional<Cita> buscarPorId(Integer id) {
        return citaRepo.findById(id);
    }

    @Override
    public void guardar(Cita cita) {
        citaRepo.save(cita);
    }

    @Override
    public void eliminar(Integer id) {
        citaRepo.deleteById(id);
    }
}
