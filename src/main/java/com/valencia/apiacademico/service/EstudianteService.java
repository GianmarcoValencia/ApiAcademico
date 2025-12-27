package com.valencia.apiacademico.service;

import com.valencia.apiacademico.model.Estudiante;
import com.valencia.apiacademico.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> listarEstudiantes() {
        return estudianteRepository.findAll();
    }

    public Estudiante guardarEstudiante(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public Optional<Estudiante> obtenerEstudiantePorId(Integer id) {
        return estudianteRepository.findById(id);
    }

    public void eliminarEstudiante(Integer id) {
        estudianteRepository.deleteById(id);
    }
}
