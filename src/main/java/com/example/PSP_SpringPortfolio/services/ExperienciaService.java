package com.example.PSP_SpringPortfolio.services;
import com.example.PSP_SpringPortfolio.models.Experiencia;
import com.example.PSP_SpringPortfolio.repositories.ExperienciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperienciaService {
    @Autowired
    private ExperienciaRepository repo;
    public List<Experiencia> getAll() {
        return repo.findAll();
    }
    public Experiencia get(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Experiencia add(Experiencia e) {
        return repo.save(e);
    }
    public Experiencia update(Long id, Experiencia e) {
        e.setId(id);
        return repo.save(e);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
