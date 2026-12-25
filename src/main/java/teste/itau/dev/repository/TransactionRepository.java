package teste.itau.dev.repository;

import org.springframework.stereotype.Repository;
import teste.itau.dev.entity.TransactionEntity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Repository
public class TransactionRepository {
    private final Queue<TransactionEntity> transactions = new ConcurrentLinkedQueue<>();

    //Salvar Transações
    public void salvarDados(TransactionEntity transactionEntity) {
        transactions.add(transactionEntity);
    }

    //Deletar transações
    public void deletar() {
        transactions.clear();
    }

    //Devolver as transações dentro dos 60 segundos
    public List<TransactionEntity> findSince(OffsetDateTime dateTime) {
        return transactions.stream()
                .filter(t -> !t.getDateTime().isBefore(dateTime))
                .toList();
    }
}
