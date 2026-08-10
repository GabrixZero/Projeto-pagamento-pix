package com.projeto.itau.domain.exception;

public class ChaveDuplicadaException extends RuntimeException {
    public ChaveDuplicadaException(String valor_chave) {
        super("Chave PIX com valor '" + valor_chave + "' já está registrada para outro correntista.");
    }
}
