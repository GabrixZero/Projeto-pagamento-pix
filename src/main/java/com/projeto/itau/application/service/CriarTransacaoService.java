package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.TransacaoRepository;
import com.projeto.itau.application.port.in.CriarTransacaoUseCase;
import com.projeto.itau.domain.dto.CriarTransacaoRequest;
import com.projeto.itau.domain.dto.Status;
import com.projeto.itau.domain.entity.Transacao;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CriarTransacaoService implements CriarTransacaoUseCase {

    private final TransacaoRepository transacaoRepository;

    public CriarTransacaoService(TransacaoRepository  transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public Transacao criarTransacao(CriarTransacaoRequest request){
        Transacao transacao = Transacao.builder()
                .tipo_Chave(request.tipo_Chave())
                .valor_Chave(request.valor_Chave())
                .tipo_Conta(request.tipo_Conta())
                .numero_Agencia(Integer.parseInt(request.numero_Agencia()))
                .numero_Conta(Integer.parseInt(request.numero_Conta()))
                .nome_Titular(request.nome_Titular())
                .valor_Pagamento(request.valor_Pagamento())
                .status_Pagamento(Status.ABERTO)
                .data_Pagamento(LocalDateTime.now())
                .build();

        return transacaoRepository.save(transacao);
    }
}