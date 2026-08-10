package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.application.port.in.IncluirChavePixUseCase;
import com.projeto.itau.domain.dto.IncluirChavePixRequest;
import com.projeto.itau.domain.entity.ChavePix;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class IncluirChavePixService implements IncluirChavePixUseCase {

    private final ChavePixRepository chavePixRepository;

    public IncluirChavePixService(ChavePixRepository chavePixRepository) {
        this.chavePixRepository = chavePixRepository;
    }

    @Override
    public ChavePix incluirChavePix(IncluirChavePixRequest request) {
        ChavePix chavePix = ChavePix.builder()
                .tipo_chave(request.getTipo_chave())
                .valor_chave(request.getValor_chave())
                .tipo_conta(request.getTipo_conta())
                .numero_agencia(request.getNumero_agencia())
                .numero_conta(request.getNumero_conta())
                .nome_correntista(request.getNome_correntista())
                .sobrenome_correntista(request.getSobrenome_correntista())
                .data_hora_inclusao(LocalDateTime.now())
                .build();

        return chavePixRepository.save(chavePix);
    }
}
