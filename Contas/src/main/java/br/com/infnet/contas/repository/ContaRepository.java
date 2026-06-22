package br.com.infnet.contas.repository;

import br.com.infnet.contas.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
