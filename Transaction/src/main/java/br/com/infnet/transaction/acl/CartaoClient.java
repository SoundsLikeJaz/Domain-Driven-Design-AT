package br.com.infnet.transaction.acl;

import br.com.infnet.transaction.acl.dto.CartaoResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CartaoClient {

    private final RestClient restClient;

    public CartaoClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public CartaoResponseDTO buscar(Long id) {
        return restClient.get()
                .uri("http://localhost:8080/cartoes/{id}", id)
                .retrieve()
                .body(CartaoResponseDTO.class);
    }
}

