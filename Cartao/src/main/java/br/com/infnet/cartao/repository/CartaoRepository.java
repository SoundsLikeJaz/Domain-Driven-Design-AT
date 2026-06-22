package br.com.infnet.cartao.repository;

import br.com.infnet.cartao.model.Cartao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CartaoRepository extends JpaRepository<Cartao, Long> {
    @Modifying
    @Query("""
       UPDATE Cartao c
       SET c.ativo = false
       WHERE c.userId = :userId
       AND c.id <> :cartaoId
       """)
    void desativarOutrosCartoes(Long userId, Long cartaoId);

    List<Cartao> findByUserId(Long userId);
}
