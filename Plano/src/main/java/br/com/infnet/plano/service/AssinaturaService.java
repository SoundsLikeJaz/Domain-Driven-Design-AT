package br.com.infnet.plano.service;

import br.com.infnet.plano.model.Assinatura;
import br.com.infnet.plano.repository.AssinaturaRepository;
import br.com.infnet.plano.repository.PlanoRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AssinaturaService {

    private final AssinaturaRepository assinaturaRepository;

    public AssinaturaService(AssinaturaRepository assinaturaRepository) {
        this.assinaturaRepository = assinaturaRepository;
    }

    public Assinatura save(Assinatura assinatura) {
        return this.assinaturaRepository.save(assinatura);
    }

    public List<Assinatura> findByUserId(Long userId) {
        return this.assinaturaRepository.findByUserId(userId);
    }

    public Assinatura findById(Long id) {
        return this.assinaturaRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Assinatura update(Long id, Assinatura assinatura) {
        findById(id);

        return this.assinaturaRepository.save(assinatura);
    }

    public void delete(Long id) {
        this.assinaturaRepository.deleteById(id);
    }

    @Transactional
    public Assinatura ativarAssinatura(Long userId, Long assinaturaId) {
        this.assinaturaRepository.desativarAssinaturas(userId);

        Assinatura assinatura = findById(assinaturaId);

        assinatura.setAtivo(true);

        return this.assinaturaRepository.save(assinatura);
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
