package com.example.PSP_SpringPortfolio.converters;

import com.example.PSP_SpringPortfolio.models.Proyecto;
import com.example.PSP_SpringPortfolio.repositories.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ProyectoConverter implements Converter<String, Proyecto> {
    @Autowired private ProyectoRepository proyectoRepository;

    @Override
    public Proyecto convert(String source) {
        return proyectoRepository.findById(Long.parseLong(source)).orElse(null);
    }
}
