package com.projeto.itau.domain.exception;

public class LimiteChavesExcedidoException extends RuntimeException {
    public LimiteChavesExcedidoException(String tipo_pessoa) {
        super("Limite de chaves PIX excedido para " + tipo_pessoa + ".");
    }
}
