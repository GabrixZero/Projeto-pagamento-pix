package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.entity.ChavePix;
import java.util.List;

public interface ConsultarChavePixUseCase {
    List<ChavePix> consultarChavePix();
}
