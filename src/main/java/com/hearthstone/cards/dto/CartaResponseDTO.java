package com.hearthstone.cards.dto;

import com.hearthstone.cards.model.Carta;
import com.hearthstone.cards.model.ClasseCarta;
import com.hearthstone.cards.model.TipoCarta;

public record CartaResponseDTO(
        Long id,
        String nome,
        String descricao,
        Integer ataque,
        Integer defesa,
        TipoCarta tipo,
        ClasseCarta classe
) {

    public static CartaResponseDTO fromEntity(Carta carta) {
        return new CartaResponseDTO(
                carta.getId(),
                carta.getNome(),
                carta.getDescricao(),
                carta.getAtaque(),
                carta.getDefesa(),
                carta.getTipo(),
                carta.getClasse()
        );
    }
}
