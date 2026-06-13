package com.hearthstone.cards.dto;

import com.hearthstone.cards.model.ClasseCarta;
import com.hearthstone.cards.model.TipoCarta;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CartaRequestDTO(

        @NotBlank(message = "O nome da carta e obrigatorio")
        String nome,

        @NotBlank(message = "A descricao da carta e obrigatoria")
        String descricao,

        @NotNull(message = "O ataque e obrigatorio")
        @Min(value = 0, message = "O ataque deve ser no minimo 0")
        @Max(value = 10, message = "O ataque deve ser no maximo 10")
        Integer ataque,

        @NotNull(message = "A defesa e obrigatoria")
        @Min(value = 0, message = "A defesa deve ser no minimo 0")
        @Max(value = 10, message = "A defesa deve ser no maximo 10")
        Integer defesa,

        @NotNull(message = "O tipo da carta e obrigatorio (MAGIA ou CRIATURA)")
        TipoCarta tipo,

        @NotNull(message = "A classe da carta e obrigatoria (MAGO, PALADINO, CACADOR, DRUIDA ou QUALQUER)")
        ClasseCarta classe
) {
}
