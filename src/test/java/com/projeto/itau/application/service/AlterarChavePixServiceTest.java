package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.domain.dto.AlterarChavePixRequest;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChaveInativaException;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("AlterarChavePixService Tests")
class AlterarChavePixServiceTest {

    @Mock
    private ChavePixRepository chavePixRepository;

    @InjectMocks
    private AlterarChavePixService alterarChavePixService;

    private String chaveId;
    private ChavePix chavePix;
    private AlterarChavePixRequest request;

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

        request = new AlterarChavePixRequest(
                TipoConta.POUPANCA,
                9999,
                11122233,
                "João Alterado",
                "Silva Alterado"
        );
    }

    @Test
    @DisplayName("Deve alterar chave PIX com sucesso")
    void deveAlterarChavePixComSucesso() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ChavePix resultado = alterarChavePixService.alterarChavePix(chaveId, request);

        assertThat(resultado)
                .satisfies(chave -> {
                    assertThat(chave.getTipo_conta()).isEqualTo(TipoConta.POUPANCA);
                    assertThat(chave.getNumero_agencia()).isEqualTo(9999);
                    assertThat(chave.getNumero_conta()).isEqualTo(11122233);
                    assertThat(chave.getNome_correntista()).isEqualTo("João Alterado");
                    assertThat(chave.getSobrenome_correntista()).isEqualTo("Silva Alterado");
                });

        verify(chavePixRepository).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Não deve alterar tipo_chave e valor_chave")
    void naoDeveAlterarTipoChaveEValorChave() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ChavePix resultado = alterarChavePixService.alterarChavePix(chaveId, request);

        assertThat(resultado.getTipo_chave()).isEqualTo(TipoChave.CPF);
        assertThat(resultado.getValor_chave()).isEqualTo("12345678901");
    }

    @Test
    @DisplayName("Deve lançar exceção quando chave PIX não encontrada")
    void deveLancarExcecaoQuandoChavePixNaoEncontrada() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> alterarChavePixService.alterarChavePix(chaveId, request))
                .isInstanceOf(ChavePixNaoEncontradaException.class)
                .hasMessageContaining("Chave PIX com ID " + chaveId + " não encontrada");

        verify(chavePixRepository, never()).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar alterar chave PIX inativa")
    void deveLancarExcecaoAoTentarAlterarChavePixInativa() {
        chavePix.setData_hora_inativacao(LocalDateTime.now());
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));

        assertThatThrownBy(() -> alterarChavePixService.alterarChavePix(chaveId, request))
                .isInstanceOf(ChaveInativaException.class)
                .hasMessageContaining("Chave PIX com ID " + chaveId + " já foi inativada");

        verify(chavePixRepository, never()).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve salvar chave PIX alterada no repositório")
    void deveSalvarChavePixAlteradaNoRepositorio() {
        when(chavePixRepository.findById(chaveId)).thenReturn(Optional.of(chavePix));
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        alterarChavePixService.alterarChavePix(chaveId, request);

        verify(chavePixRepository).findById(chaveId);
        verify(chavePixRepository).save(any(ChavePix.class));
    }
}
