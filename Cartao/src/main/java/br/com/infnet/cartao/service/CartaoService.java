package br.com.infnet.cartao.service;

import br.com.infnet.cartao.model.Cartao;
import br.com.infnet.cartao.repository.CartaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CartaoService {

    private final CartaoRepository cartaoRepository;

    public CartaoService(CartaoRepository cartaoRepository) {
        this.cartaoRepository = cartaoRepository;
    }

    public Cartao create(Cartao cartao) {
        return cartaoRepository.save(cartao);
    }

    public List<Cartao> findByUser(Long userId) {
        return cartaoRepository.findByUserId(userId);
    }

    public Cartao getCartao(Long id) {
        return cartaoRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Cartao update(Long id, Cartao cartao) {
        getCartao(id);

        return cartaoRepository.save(cartao);
    }

    public void delete(Long id) {
        getCartao(id);
    }

    @Transactional
    public void ativar(Long userId, Long cartaoId) {
        cartaoRepository.desativarOutrosCartoes(userId, cartaoId);

        Cartao cartao = this.getCartao(cartaoId);

        cartao.setAtivo(true);

        cartaoRepository.save(cartao);
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
