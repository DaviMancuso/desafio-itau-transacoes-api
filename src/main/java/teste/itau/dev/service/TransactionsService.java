package teste.itau.dev.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import teste.itau.dev.dto.request.TransactionRequest;
import teste.itau.dev.entity.TransactionEntity;
import teste.itau.dev.exception.BusinessException;
import teste.itau.dev.mapper.TransactionMapper;
import teste.itau.dev.repository.TransactionRepository;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class TransactionsService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper  transactionMapper;

    // TRATAR A HORA ERRADA
    public void salvar (TransactionRequest transactionRequest) {
        if (transactionRequest.dataHora().isAfter(OffsetDateTime.now())) {
            throw new BusinessException("Error: Data hora errados!");
        }
        TransactionEntity entity = transactionMapper.toEntity(transactionRequest);
        transactionRepository.salvarDados(entity);
    }

    // DELETAR VINDO DO REPOSITORY
    public void deletar() {
        transactionRepository.deletar();
    }
}
