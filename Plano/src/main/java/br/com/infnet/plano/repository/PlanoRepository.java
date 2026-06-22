package br.com.infnet.plano.repository;

import br.com.infnet.plano.model.Plano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanoRepository extends JpaRepository<Plano, Long> {
}
