package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.domain.dto.IncluirChavePixRequest;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("IncluirChavePixService Tests")
class IncluirChavePixServiceTest {

    @Mock
    private ChavePixRepository chavePixRepository;

    @InjectMocks
    private IncluirChavePixService incluirChavePixService;

    private IncluirChavePixRequest request;
    private ChavePix chavePixSalva;

    @BeforeEach
    void setUp() {
        request = new IncluirChavePixRequest(
                TipoChave.CPF,
                "12345678901",
                TipoConta.CORRENTE,
                1234,
                56789012,
                "João",
                "Silva"
        );

        chavePixSalva = ChavePix.builder()
                .id("550e8400-e29b-41d4-a716-446655440000")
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
    @DisplayName("Deve incluir chave PIX com sucesso")
    void deveIncluirChavePixComSucesso() {
        when(chavePixRepository.save(any(ChavePix.class))).thenReturn(chavePixSalva);

        ChavePix resultado = incluirChavePixService.incluirChavePix(request);

        assertThat(resultado)
                .isNotNull()
                .satisfies(chave -> {
                    assertThat(chave.getTipo_chave()).isEqualTo(TipoChave.CPF);
                    assertThat(chave.getValor_chave()).isEqualTo("12345678901");
                    assertThat(chave.getTipo_conta()).isEqualTo(TipoConta.CORRENTE);
                    assertThat(chave.getNumero_agencia()).isEqualTo(1234);
                    assertThat(chave.getNumero_conta()).isEqualTo(56789012);
                    assertThat(chave.getNome_correntista()).isEqualTo("João");
                    assertThat(chave.getSobrenome_correntista()).isEqualTo("Silva");
                });

        verify(chavePixRepository).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve incluir chave PIX sem sobrenome do correntista")
    void deveIncluirChavePixSemSobrenome() {
        IncluirChavePixRequest requestSemSobrenome = new IncluirChavePixRequest(
                TipoChave.EMAIL,
                "teste@example.com",
                TipoConta.POUPANCA,
                5678,
                87654321,
                "Maria",
                null
        );

        chavePixSalva.setTipo_chave(TipoChave.EMAIL);
        chavePixSalva.setValor_chave("teste@example.com");
        chavePixSalva.setSobrenome_correntista(null);

        when(chavePixRepository.save(any(ChavePix.class))).thenReturn(chavePixSalva);

        ChavePix resultado = incluirChavePixService.incluirChavePix(requestSemSobrenome);

        assertThat(resultado.getSobrenome_correntista()).isNull();
        assertThat(resultado.getTipo_chave()).isEqualTo(TipoChave.EMAIL);
    }

    @Test
    @DisplayName("Deve salvar chave PIX no repositório")
    void deveSalvarChavePixNoRepositorio() {
        when(chavePixRepository.save(any(ChavePix.class))).thenReturn(chavePixSalva);

        incluirChavePixService.incluirChavePix(request);

        verify(chavePixRepository).save(any(ChavePix.class));
    }

    @Test
    @DisplayName("Deve definir data_hora_inclusao ao incluir chave PIX")
    void deveDefinirDataHoraInclusaoAoIncluirChavePix() {
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ChavePix resultado = incluirChavePixService.incluirChavePix(request);

        assertThat(resultado.getData_hora_inclusao()).isNotNull();
    }

    @Test
    @DisplayName("Não deve definir data_hora_inativacao ao incluir chave PIX")
    void naoDeveDefinirDataHoraInativacaoAoIncluirChavePix() {
        when(chavePixRepository.save(any(ChavePix.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ChavePix resultado = incluirChavePixService.incluirChavePix(request);

        assertThat(resultado.getData_hora_inativacao()).isNull();
    }
}
