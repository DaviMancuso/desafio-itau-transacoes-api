package teste.itau.dev.mapper;

import org.springframework.stereotype.Component;
import teste.itau.dev.dto.request.TransactionRequest;
import teste.itau.dev.entity.TransactionEntity;

@Component
public class TransactionMapper {
    public TransactionEntity toEntity (
            TransactionRequest transactionRequest) {
        return new TransactionEntity(
                transactionRequest.valor(),
                transactionRequest.dataHora()
        );
    }
}
