package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.TransacaoRepository;
import com.projeto.itau.application.port.in.ListarTransacoesUseCase;
import com.projeto.itau.domain.entity.Transacao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarTransacoesService implements ListarTransacoesUseCase {

    private final TransacaoRepository transacaoRepository;

    public ListarTransacoesService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public List<Transacao> listarTransacoes(){
        return transacaoRepository.findAll();
    }
}
