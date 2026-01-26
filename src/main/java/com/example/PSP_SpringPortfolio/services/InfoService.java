package com.example.PSP_SpringPortfolio.services;

import com.example.PSP_SpringPortfolio.models.Info;
import com.example.PSP_SpringPortfolio.repositories.InfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InfoService {
    @Autowired
    private InfoRepository repo;

    public List<Info> getAll() {
        return repo.findAll();
    }
    public Info get(Long id) {
        return repo.findById(id).orElse(null);
    }
    public Info add(Info i) {
        return repo.save(i);
    }
    public Info update(Long id, Info i) {
        i.setId(id);
        return repo.save(i);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
