package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.application.port.in.ConsultarChavePixPorIdUseCase;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import org.springframework.stereotype.Service;

@Service
public class ConsultarChavePixPorIdService implements ConsultarChavePixPorIdUseCase {

    private final ChavePixRepository chavePixRepository;

    public ConsultarChavePixPorIdService(ChavePixRepository chavePixRepository) {
        this.chavePixRepository = chavePixRepository;
    }

    @Override
    public ChavePix consultarChavePixPorId(String id) {
        return chavePixRepository.findById(id)
                .orElseThrow(() -> new ChavePixNaoEncontradaException(id));
    }
}
