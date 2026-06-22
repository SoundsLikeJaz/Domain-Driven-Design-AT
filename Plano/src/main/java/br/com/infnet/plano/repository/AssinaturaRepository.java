package br.com.infnet.plano.repository;

import br.com.infnet.plano.model.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssinaturaRepository extends JpaRepository<Assinatura, Long> {
    List<Assinatura> findByUserId(Long userId);

    @Modifying
    @Query("""
    UPDATE Assinatura a
    SET a.ativo = false
    WHERE a.userId = :userId
    """)
    void desativarAssinaturas(Long userId);
}
