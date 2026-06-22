package br.com.infnet.transaction.services;

import br.com.infnet.transaction.models.Transaction;
import br.com.infnet.transaction.models.Violacao;
import br.com.infnet.transaction.repositories.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AntifraudeService {

    private final TransactionRepository transactionRepository;

    public AntifraudeService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Violacao verificar(Transaction transaction) {

        Violacao violacao = verificarAltaFrequencia(transaction);

        if (violacao != null) {
            return violacao;
        }

        violacao = verificarDuplicidade(transaction);

        return violacao;
    }

    private Violacao verificarAltaFrequencia(Transaction transaction) {

        long quantidade = transactionRepository.contarTransacoesRecentes(
                transaction.getUserId(),
                LocalDateTime.now().minusMinutes(2)
        );

        return quantidade >= 3
                ? Violacao.ALTA_FREQUENCIA
                : null;
    }

    private Violacao verificarDuplicidade(Transaction transaction) {

        long quantidade = transactionRepository.contarDuplicadas(
                transaction.getUserId(),
                transaction.getComerciante(),
                transaction.getValor(),
                LocalDateTime.now().minusMinutes(2)
        );

        return quantidade >= 2
                ? Violacao.TRANSACAO_DUPLICADA
                : null;
    }
}
