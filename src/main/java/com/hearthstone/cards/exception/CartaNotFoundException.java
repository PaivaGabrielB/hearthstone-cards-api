package com.hearthstone.cards.exception;

public class CartaNotFoundException extends RuntimeException {

    public CartaNotFoundException(Long id) {
        super("Carta nao encontrada com o id: " + id);
    }
}
