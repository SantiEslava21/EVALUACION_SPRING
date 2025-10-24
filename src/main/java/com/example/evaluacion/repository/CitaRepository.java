package com.example.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.evaluacion.model.Cita;

public interface CitaRepository extends JpaRepository<Cita, Integer> { }
