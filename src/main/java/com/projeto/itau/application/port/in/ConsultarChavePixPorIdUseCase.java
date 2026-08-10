package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.entity.ChavePix;

public interface ConsultarChavePixPorIdUseCase {
    ChavePix consultarChavePixPorId(String id);
}
