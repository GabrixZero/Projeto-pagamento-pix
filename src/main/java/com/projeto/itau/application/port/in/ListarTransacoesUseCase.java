package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.entity.Transacao;
import java.util.List;

public interface ListarTransacoesUseCase {
    List<Transacao> listarTransacoes();
}
