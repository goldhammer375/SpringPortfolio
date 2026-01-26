package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Estudio;
import com.example.PSP_SpringPortfolio.repositories.EstudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudioService {
    @Autowired
    private EstudioRepository repo;

    public List<Estudio> getAll() {
        return repo.findAll();
    }
    public Estudio get(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Estudio add(Estudio e) {
        return repo.save(e);
    }
    public Estudio update(Long id, Estudio e) {
        e.setId(id);
        return repo.save(e);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
