package com.projeto.itau.domain.exception;

public class ChavePixNaoEncontradaException extends RuntimeException {
    public ChavePixNaoEncontradaException(String id) {
        super("Chave PIX com ID " + id + " não encontrada.");
    }
}
