package br.com.infnet.transaction.repositories;

import br.com.infnet.transaction.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
    SELECT COUNT(t)
    FROM Transaction t
    WHERE t.userId = :userId
      AND t.dataHora >= :limite
      AND t.aceita = true
    """)
    long contarTransacoesRecentes(Long userId, LocalDateTime limite);

    @Query("""
    SELECT COUNT(t)
    FROM Transaction t
    WHERE t.userId = :userId
      AND t.comerciante = :comerciante
      AND t.valor = :valor
      AND t.dataHora >= :limite
      AND t.aceita = true
    """)
    long contarDuplicadas(Long userId, String comerciante,
                          Double valor, LocalDateTime limite);

    List<Transaction> findByUserId(Long userId);
}
