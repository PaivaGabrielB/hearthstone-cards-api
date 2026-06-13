package com.hearthstone.cards.repository;

import com.hearthstone.cards.model.Carta;
import com.hearthstone.cards.model.ClasseCarta;
import com.hearthstone.cards.model.TipoCarta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CartaRepository extends JpaRepository<Carta, Long> {

    @Query("SELECT c FROM Carta c WHERE " +
            "(:id IS NULL OR c.id = :id) AND " +
            "(:nome IS NULL OR LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
            "(:classe IS NULL OR c.classe = :classe) AND " +
            "(:tipo IS NULL OR c.tipo = :tipo)")
    List<Carta> filtrarCartas(@Param("id") Long id,
                              @Param("nome") String nome,
                              @Param("classe") ClasseCarta classe, // <-- Mudou para ClasseCarta
                              @Param("tipo") TipoCarta tipo);      // <-- Mudou para TipoCarta
}
