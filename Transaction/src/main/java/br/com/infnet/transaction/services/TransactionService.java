package br.com.infnet.transaction.services;

import br.com.infnet.transaction.acl.CartaoACL;
import br.com.infnet.transaction.models.Transaction;
import br.com.infnet.transaction.models.Violacao;
import br.com.infnet.transaction.repositories.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AntifraudeService antifraudeService;
    private final CartaoACL cartaoACL;

    public TransactionService(
            TransactionRepository transactionRepository,
            AntifraudeService antifraudeService,
            CartaoACL cartaoACL) {

        this.transactionRepository = transactionRepository;
        this.antifraudeService = antifraudeService;
        this.cartaoACL = cartaoACL;
    }

    public Transaction realizarTransacao(Transaction transaction) {

        if (!cartaoACL.cartaoAtivo(transaction.getCartaoId())) {
            transaction.setAceita(false);
            transaction.setViolacao(Violacao.CARTAO_INATIVO);

            return this.transactionRepository.save(transaction);
        }

        Violacao violacao = antifraudeService.verificar(transaction);

        if (violacao != null) {
            transaction.setAceita(false);
            transaction.setViolacao(violacao);

            return this.transactionRepository.save(transaction);
        }

        transaction.setAceita(true);
        transaction.setViolacao(null);

        return this.transactionRepository.save(transaction);
    }

    public Transaction buscarPorId(Long id) {
        return this.transactionRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public List<Transaction> listarPorUsuario(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
