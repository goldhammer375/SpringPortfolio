package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.repositories.ProyectoRepository;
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
    public Proyecto update(Long id, Proyecto p) {
        p.setId(id);
        return repo.save(p);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
