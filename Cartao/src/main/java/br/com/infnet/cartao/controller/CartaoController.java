package br.com.infnet.cartao.controller;

import br.com.infnet.cartao.model.Cartao;
import br.com.infnet.cartao.service.CartaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartao")
public class CartaoController {

    private final CartaoService cartaoService;

    public CartaoController(CartaoService cartaoService) {
        this.cartaoService = cartaoService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Cartao>> listarCartoesUser(@PathVariable Long userId) {
        return ResponseEntity.ok(this.cartaoService.findByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cartao> buscarCartao(@PathVariable Long id) {
        return ResponseEntity.ok(this.cartaoService.getCartao(id));
    }

    @PostMapping("/")
    public ResponseEntity<Cartao> salvarCartao(Cartao cartao) {
        return ResponseEntity.ok(this.cartaoService.create(cartao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cartao> atualizarCartao(@PathVariable Long id, Cartao cartao) {
        return ResponseEntity.ok(this.cartaoService.update(id, cartao));
    }

    @DeleteMapping("/")
    public ResponseEntity<Void> removerCartao(@PathVariable Long id) {
        this.cartaoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/ativar/{userId}/{cartaoId}")
    public ResponseEntity<Void> ativarCartao(@PathVariable Long userId, @PathVariable Long cartaoId) {
        this.cartaoService.ativar(userId, cartaoId);
        return ResponseEntity.noContent().build();
    }
}
