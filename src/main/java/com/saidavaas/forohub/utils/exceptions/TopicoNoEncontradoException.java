package com.saidavaas.forohub.utils.exceptions;

// Excepción personalizada para cuando no se encuentra un tópico
// Al extender RuntimeException no necesitamos declararla en la firma del método
public class TopicoNoEncontradoException extends RuntimeException {

    public TopicoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
