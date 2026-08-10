package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChaveInativaException;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("InativarChavePixService Tests")
class InativarChavePixServiceTest {

    @Mock
    private ChavePixRepository chavePixRepository;

    @InjectMocks
    private InativarChavePixService inativarChavePixService;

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
    @DisplayName("Deve inativar chave PIX com sucesso")
    void deveInativarChavePixComSucesso() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        inativarChavePixService.inativarChavePix(chaveId);

        verify(chavePixRepository).findById(chaveId);
        verify(chavePixRepository).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve definir data_hora_inativacao ao inativar chave PIX")
    void deveDefinirDataHoraInativacaoAoInativarChavePix() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));

        ArgumentCaptor<ChavePix> captor = ArgumentCaptor.forClass(ChavePix.class);
        when(chavePixRepository.save(captor.capture())).thenAnswer(invocation -> invocation.getArgument(0));

        inativarChavePixService.inativarChavePix(chaveId);

        assertThat(captor.getValue().getData_hora_inativacao()).isNotNull();
    }

    @Test
    @DisplayName("Deve lançar exceção quando chave PIX não encontrada")
    void deveLancarExcecaoQuandoChavePixNaoEncontrada() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> inativarChavePixService.inativarChavePix(chaveId))
                .isInstanceOf(ChavePixNaoEncontradaException.class)
                .hasMessageContaining("Chave PIX com ID " + chaveId + " não encontrada");

        verify(chavePixRepository, never()).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar inativar chave PIX já inativa")
    void deveLancarExcecaoAoTentarInativarChavePixJaInativa() {
        chavePix.setData_hora_inativacao(LocalDateTime.now());
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));

        assertThatThrownBy(() -> inativarChavePixService.inativarChavePix(chaveId))
                .isInstanceOf(ChaveInativaException.class)
                .hasMessageContaining("Chave PIX com ID " + chaveId + " já foi inativada");

        verify(chavePixRepository, never()).save(any(ChavePix.class));
    }
}
