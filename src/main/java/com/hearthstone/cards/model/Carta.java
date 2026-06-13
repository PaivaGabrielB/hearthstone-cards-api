package com.hearthstone.cards.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "carta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Carta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;

    @Column(name = "descricao", nullable = false, length = 1000)
    private String descricao;

    private Integer ataque;

    private Integer defesa;

    @Enumerated(EnumType.STRING)
    private TipoCarta tipo;

    @Enumerated(EnumType.STRING)
    private ClasseCarta classe;
}
