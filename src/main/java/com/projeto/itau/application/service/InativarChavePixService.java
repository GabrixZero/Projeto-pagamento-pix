package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.application.port.in.InativarChavePixUseCase;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import com.projeto.itau.domain.exception.ChaveInativaException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InativarChavePixService implements InativarChavePixUseCase {

    private final ChavePixRepository chavePixRepository;

    public InativarChavePixService(ChavePixRepository chavePixRepository) {
        this.chavePixRepository = chavePixRepository;
    }

    @Override
    public void inativarChavePix(String id) {
        ChavePix chavePix = chavePixRepository.findById(id)
                .orElseThrow(() -> new ChavePixNaoEncontradaException(id));

        if (chavePix.getData_hora_inativacao() != null) {
            throw new ChaveInativaException(id);
        }

        chavePix.setData_hora_inativacao(LocalDateTime.now());
        chavePixRepository.save(chavePix);
    }
}
