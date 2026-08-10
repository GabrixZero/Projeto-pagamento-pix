package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.TransacaoRepository;
import com.projeto.itau.application.port.in.RemoverTransacaoUseCase;
import com.projeto.itau.domain.exception.TransacaoNaoEncontradaException;
import org.springframework.stereotype.Service;

@Service
public class RemoverTransacaoService implements RemoverTransacaoUseCase {

    private final TransacaoRepository transacaoRepository;

    public RemoverTransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public void removerTransacao(String id) {
        transacaoRepository.findById(id)
                .orElseThrow(() -> new TransacaoNaoEncontradaException(id));

        transacaoRepository.deleteById(id);
    }
}
