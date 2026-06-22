package br.com.infnet.transaction.acl;

import br.com.infnet.transaction.acl.dto.CartaoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CartaoACL {

    private final CartaoClient cartaoClient;

    public CartaoACL(CartaoClient cartaoClient) {
        this.cartaoClient = cartaoClient;
    }

    public boolean cartaoAtivo(Long cartaoId) {

        CartaoResponseDTO dto = cartaoClient.buscar(cartaoId);

        return dto != null && Boolean.TRUE.equals(dto.getAtivo());
    }
}
