package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.repositories.ProyectoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoService {
    @Autowired
    private ProyectoRepository repo;
    public List<Proyecto> getAll() {
        return repo.findAll();
    }
    public Proyecto get(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Proyecto add(Proyecto p) {
        return repo.save(p);
    }
    @Transactional
    public Proyecto update(Long id, Proyecto p) {
        p.setId(id);
        Proyecto proyecto = repo.findById(id).orElse(null);
        proyecto.setName(p.getName());
        proyecto.setDescription(p.getDescription());
        proyecto.setGithubUrl(p.getGithubUrl());
        proyecto.setImageUrl(p.getImageUrl());
        proyecto.setDate(p.getDate());

        List<Lenguaje> list = proyecto.getLanguages();
        list.clear();
        list.addAll(p.getLanguages());

        return repo.save(p);
    }
    @Transactional
    public void delete(Long id) {
        Proyecto p = repo.findById(id).orElse(null);
        for (Lenguaje l : p.getLanguages()) {
            l.getProjects().remove(p);
        }
        repo.deleteById(id);
    }
}
