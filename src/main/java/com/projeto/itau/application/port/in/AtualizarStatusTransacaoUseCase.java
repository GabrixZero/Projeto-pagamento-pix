package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.dto.AtualizarStatusTransacaoRequest;
import com.projeto.itau.domain.entity.Transacao;

public interface AtualizarStatusTransacaoUseCase {
    Transacao atualizarStatusTransacao(String id, AtualizarStatusTransacaoRequest request);
}
