package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ConsultarChavePixPorIdService Tests")
class ConsultarChavePixPorIdServiceTest {

    @Mock
    private ChavePixRepository chavePixRepository;

    @InjectMocks
    private ConsultarChavePixPorIdService consultarChavePixPorIdService;

    private String chaveId;
    private ChavePix chavePix;

    @BeforeEach
    void setUp() {
        chaveId = "550e8400-e29b-41d4-a716-446655440000";
        chavePix = ChavePix.builder()
                .id(chaveId)
                .tipo_chave(TipoChave.CPF)
                .valor_chave("12345678901")
                .tipo_conta(TipoConta.CORRENTE)
                .numero_agencia(1234)
                .numero_conta(56789012)
                .nome_correntista("João")
                .sobrenome_correntista("Silva")
                .data_hora_inclusao(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Deve consultar chave PIX por ID com sucesso")
    void deveConsultarChavePixPorIdComSucesso() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));

        ChavePix resultado = consultarChavePixPorIdService.consultarChavePixPorId(chaveId);

        assertThat(resultado)
                .isNotNull()
                .isEqualTo(chavePix);

        verify(chavePixRepository).findById(chaveId);
    }

    @Test
    @DisplayName("Deve retornar chave PIX com dados corretos")
    void deveRetornarChavePixComDadosCorretos() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));

        ChavePix resultado = consultarChavePixPorIdService.consultarChavePixPorId(chaveId);

        assertThat(resultado)
                .satisfies(chave -> {
                    assertThat(chave.getId()).isEqualTo(chaveId);
                    assertThat(chave.getNome_correntista()).isEqualTo("João");
                    assertThat(chave.getTipo_chave()).isEqualTo(TipoChave.CPF);
                });
    }

    @Test
    @DisplayName("Deve lançar exceção quando chave PIX não encontrada")
    void deveLancarExcecaoQuandoChavePixNaoEncontrada() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> consultarChavePixPorIdService.consultarChavePixPorId(chaveId))
                .isInstanceOf(ChavePixNaoEncontradaException.class)
                .hasMessageContaining("Chave PIX com ID " + chaveId + " não encontrada");

        verify(chavePixRepository).findById(chaveId);
    }
}
