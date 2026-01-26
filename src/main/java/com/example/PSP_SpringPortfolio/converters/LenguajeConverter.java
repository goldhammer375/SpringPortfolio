package com.example.PSP_SpringPortfolio.converters;

import com.example.PSP_SpringPortfolio.models.Lenguaje;
import com.example.PSP_SpringPortfolio.repositories.LenguajeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class LenguajeConverter implements Converter<String, Lenguaje> {
    @Autowired private LenguajeRepository lenguajeRepository;

    @Override
    public Lenguaje convert(String source) {
        return lenguajeRepository.findById(Long.parseLong(source)).orElse(null);
    }
}
