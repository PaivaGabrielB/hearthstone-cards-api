package com.hearthstone.cards.controller;

import com.hearthstone.cards.dto.CartaRequestDTO;
import com.hearthstone.cards.dto.CartaResponseDTO;
import com.hearthstone.cards.model.ClasseCarta;
import com.hearthstone.cards.model.TipoCarta;
import com.hearthstone.cards.service.CartaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/carta")
public class CartaController {

    private final CartaService cartaService;

    public CartaController(CartaService cartaService) {
        this.cartaService = cartaService;
    }

    @PostMapping
    public ResponseEntity<CartaResponseDTO> cadastrar(@RequestBody @Valid CartaRequestDTO request) {
        CartaResponseDTO cartaCriada = cartaService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cartaCriada);
    }

    @GetMapping
    public ResponseEntity<List<CartaResponseDTO>> listarTodas() {
        List<CartaResponseDTO> cartas = cartaService.listarTodas();
        return ResponseEntity.ok(cartas);
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<CartaResponseDTO>> listarComFiltro(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) ClasseCarta classe,
            @RequestParam(required = false) TipoCarta tipo) {

        List<CartaResponseDTO> cartas = cartaService.buscar(id, nome, classe, tipo);
        return ResponseEntity.ok(cartas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cartaService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        cartaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
