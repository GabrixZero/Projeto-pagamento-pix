package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.application.port.in.AlterarChavePixUseCase;
import com.projeto.itau.domain.dto.AlterarChavePixRequest;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import com.projeto.itau.domain.exception.ChaveInativaException;
import org.springframework.stereotype.Service;

@Service
public class AlterarChavePixService implements AlterarChavePixUseCase {

    private final ChavePixRepository chavePixRepository;

    public AlterarChavePixService(ChavePixRepository chavePixRepository) {
        this.chavePixRepository = chavePixRepository;
    }

    @Override
    public ChavePix alterarChavePix(String id, AlterarChavePixRequest request) {
        ChavePix chavePix = chavePixRepository.findById(id)
                .orElseThrow(() -> new ChavePixNaoEncontradaException(id));

        if (chavePix.getData_hora_inativacao() != null) {
            throw new ChaveInativaException(id);
        }

        chavePix.setTipo_conta(request.getTipo_conta());
        chavePix.setNumero_agencia(request.getNumero_agencia());
        chavePix.setNumero_conta(request.getNumero_conta());
        chavePix.setNome_correntista(request.getNome_correntista());
        chavePix.setSobrenome_correntista(request.getSobrenome_correntista());

        return chavePixRepository.save(chavePix);
    }
}
