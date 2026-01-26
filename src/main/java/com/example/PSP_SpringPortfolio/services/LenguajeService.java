package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.repositories.LenguajeRepository;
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
    public Lenguaje update(Long id, Lenguaje l) {
        l.setId(id);
        return repo.save(l);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
