package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.repositories.LenguajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LenguajeService {
    @Autowired
    private LenguajeRepository repo;
    public List<Lenguaje> getAll() {
        return repo.findAll();
    }
    public Lenguaje get(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Lenguaje add(Lenguaje l) {
        return repo.save(l);
    }
    @Transactional
    public Lenguaje update(Long id, Lenguaje l) {
        l.setId(id);
        Lenguaje lenguaje = repo.findById(id).orElse(null);
        lenguaje.setName(l.getName());
        lenguaje.setIconUrl(l.getIconUrl());
        List<Proyecto> list = lenguaje.getProjects();
        list.clear();
        list.addAll(l.getProjects());
        return repo.save(l);
    }
    @Transactional
    public void delete(Long id) {
        Lenguaje l = repo.findById(id).orElse(null);
        for (Proyecto p : l.getProjects()) {
            p.getLanguages().remove(l);
        }
        repo.deleteById(id);
    }
}
