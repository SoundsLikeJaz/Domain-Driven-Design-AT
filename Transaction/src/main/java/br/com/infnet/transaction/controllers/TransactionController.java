package br.com.infnet.transaction.controllers;

import br.com.infnet.transaction.models.Transaction;
import br.com.infnet.transaction.services.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/")
    public ResponseEntity<Transaction> autorizarTransacao(@RequestBody Transaction transaction) {
        return ResponseEntity.ok(this.transactionService.realizarTransacao(transaction));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(this.transactionService.buscarPorId(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Transaction>> listarPorUsuario(@PathVariable Long userId) {
        return ResponseEntity.ok(this.transactionService.listarPorUsuario(userId));
    }
}
