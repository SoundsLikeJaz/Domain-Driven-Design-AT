package br.com.infnet.plano.controller;

import br.com.infnet.plano.model.Assinatura;
import br.com.infnet.plano.service.AssinaturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assinatura")
public class AssinaturaController {

    private final AssinaturaService assinaturaService;

    public AssinaturaController(AssinaturaService assinaturaService) {
        this.assinaturaService = assinaturaService;
    }

    public ResponseEntity<Assinatura> saveAssinatura(Assinatura assinatura) {
        return ResponseEntity.ok(this.assinaturaService.save(assinatura));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Assinatura>> getAssinaturasPorUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(this.assinaturaService.findByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assinatura> getAssinaturaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(this.assinaturaService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assinatura> updateAssinatura(@PathVariable Long id, Assinatura assinatura) {
        return ResponseEntity.ok(this.assinaturaService.update(id, assinatura));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Assinatura> deleteAssinatura(@PathVariable Long id) {
        this.assinaturaService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/ativar/{userId}/{assinaturaId}")
    public ResponseEntity<Assinatura> ativarAssinatura(@PathVariable Long userId, @PathVariable Long assinaturaId) {
        return ResponseEntity.ok(this.assinaturaService.ativarAssinatura(userId, assinaturaId));
    }
}
