package com.example.evaluacion.service;

import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalServiceImplement implements ProfesionalService {

    @Autowired
    private ProfesionalRepository profesionalRepo;

    @Override
    public List<Profesional> listarTodos() {
        return profesionalRepo.findAll();
    }

    @Override
    public Optional<Profesional> buscarPorId(Integer id) {
        return profesionalRepo.findById(id);
    }

    @Override
    public void guardar(Profesional profesional) {
        profesionalRepo.save(profesional);
    }

    @Override
    public void eliminar(Integer id) {
        profesionalRepo.deleteById(id);
    }
}
