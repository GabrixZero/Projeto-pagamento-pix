package com.projeto.itau.domain.exception;

public class ChaveInativaException extends RuntimeException {
    public ChaveInativaException(String id) {
        super("Chave PIX com ID " + id + " já foi inativada.");
    }
}
