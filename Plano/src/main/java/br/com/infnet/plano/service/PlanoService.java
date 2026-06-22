package br.com.infnet.plano.service;

import br.com.infnet.plano.model.Plano;
import br.com.infnet.plano.repository.PlanoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlanoService {

    private final PlanoRepository planoRepository;

    public PlanoService(PlanoRepository planoRepository) {
        this.planoRepository = planoRepository;
    }

    public Plano save(Plano plano) {
        return this.planoRepository.save(plano);
    }

    public List<Plano> findAll() {
        return this.planoRepository.findAll();
    }

    public Plano findById(Long id) {
        return this.planoRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Plano update(Long planoId, Plano plano) {
        findById(planoId);

        return this.planoRepository.save(plano);
    }

    public void delete(Long planoId) {
        findById(planoId);

        this.planoRepository.deleteById(planoId);
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
