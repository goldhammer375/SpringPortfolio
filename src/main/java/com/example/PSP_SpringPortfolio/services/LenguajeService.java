package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.repositories.LenguajeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
        Lenguaje lDb = repo.findById(id).orElse(null);
        lDb.setName(l.getName());
        lDb.setIconUrl(l.getIconUrl());
        Set<Long> idsProyectosNuevos = l.getProjects().stream()
                .map(Proyecto::getId)
                .collect(Collectors.toSet());

        List<Proyecto> aQuitar = lDb.getProjects().stream()
                .filter(p -> !idsProyectosNuevos.contains(p.getId()))
                .toList();


        for (Proyecto p : aQuitar) {
            p.getLanguages().remove(lDb);
            lDb.getProjects().remove(p);
        }

        for (Proyecto p : l.getProjects()) {
            if (!lDb.getProjects().contains(p)) {
                p.getLanguages().add(lDb);
                lDb.getProjects().add(p);
            }
        }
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
