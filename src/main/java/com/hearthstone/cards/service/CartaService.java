package com.hearthstone.cards.service;

import com.hearthstone.cards.dto.CartaRequestDTO;
import com.hearthstone.cards.dto.CartaResponseDTO;
import com.hearthstone.cards.exception.CartaNotFoundException;
import com.hearthstone.cards.model.Carta;
import com.hearthstone.cards.model.ClasseCarta;
import com.hearthstone.cards.model.TipoCarta;
import com.hearthstone.cards.repository.CartaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class CartaService {

    private final CartaRepository cartaRepository;

    public CartaService(CartaRepository cartaRepository) {
        this.cartaRepository = cartaRepository;
    }

    public CartaResponseDTO cadastrar(CartaRequestDTO request) {
        Carta carta = Carta.builder()
                .nome(request.nome())
                .descricao(request.descricao())
                .ataque(request.ataque())
                .defesa(request.defesa())
                .tipo(request.tipo())
                .classe(request.classe())
                .build();

        Carta cartaSalva = cartaRepository.save(carta);
        return CartaResponseDTO.fromEntity(cartaSalva);
    }

    public List<CartaResponseDTO> listarTodas() {
        return cartaRepository.findAll()
                .stream()
                .map(CartaResponseDTO::fromEntity)
                .toList();
    }


    public List<CartaResponseDTO> buscar(Long id, String nome, ClasseCarta classe, TipoCarta tipo) {
        return cartaRepository.filtrarCartas(id, nome, classe, tipo) // <-- Passa os enums limpos
                .stream()
                .map(CartaResponseDTO::fromEntity)
                .toList();
    }

    public CartaResponseDTO buscarPorId(Long id) {
        Carta carta = cartaRepository.findById(id)
                .orElseThrow(() -> new CartaNotFoundException(id));

        return CartaResponseDTO.fromEntity(carta);
    }

    public void excluir(Long id) {
        if (!cartaRepository.existsById(id)) {
            throw new CartaNotFoundException(id);
        }

        cartaRepository.deleteById(id);
    }
}
