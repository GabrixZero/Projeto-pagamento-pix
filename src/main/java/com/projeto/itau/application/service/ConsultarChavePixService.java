package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.application.port.in.ConsultarChavePixUseCase;
import com.projeto.itau.domain.entity.ChavePix;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultarChavePixService implements ConsultarChavePixUseCase {

    private final ChavePixRepository chavePixRepository;

    public ConsultarChavePixService(ChavePixRepository chavePixRepository) {
        this.chavePixRepository = chavePixRepository;
    }

    @Override
    public List<ChavePix> consultarChavePix() {
        return chavePixRepository.findAll();
    }
}
