package br.com.infnet.plano.controller;

import br.com.infnet.plano.model.Plano;
import br.com.infnet.plano.service.PlanoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plano")
public class PlanoController {

    private final PlanoService planoService;

    public PlanoController(PlanoService planoService) {
        this.planoService = planoService;
    }

    @PostMapping("/")
    public ResponseEntity<Plano> addPlano(@RequestBody Plano plano) {
        return ResponseEntity.ok(this.planoService.save(plano));
    }

    @GetMapping("/")
    public ResponseEntity<List<Plano>> getPlanos() {
        return ResponseEntity.ok(this.planoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plano> getPlanoById(@PathVariable Long id) {
        return ResponseEntity.ok(this.planoService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plano> updatePlano(@PathVariable Long id, @RequestBody Plano plano) {
        return ResponseEntity.ok(this.planoService.update(id, plano));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlano(@PathVariable Long id) {
        this.planoService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
