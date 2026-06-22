package br.com.infnet.transaction.acl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartaoResponseDTO {
    private Long id;
    private String numero;
    private Boolean ativo;
    private Long userId;
}
