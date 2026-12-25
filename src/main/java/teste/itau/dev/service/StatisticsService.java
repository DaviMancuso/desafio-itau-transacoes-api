package teste.itau.dev.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import teste.itau.dev.dto.response.StatisticsResponse;
import teste.itau.dev.repository.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsService {
    private final TransactionRepository transactionRepository;

    @Value("${estatistica.intervalo-segundos:60}")
    private long intervaloSegundos;

    public StatisticsResponse calcular() {
        OffsetDateTime dateTime = OffsetDateTime.now().minusSeconds(intervaloSegundos);

        List<BigDecimal> valores = transactionRepository.findSince(dateTime)
                .stream()
                .map(t -> t.getAmount()).toList();

        if (valores.isEmpty()) {
            BigDecimal zero = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            return new StatisticsResponse(0L, zero, zero, zero, zero);
        }

        BigDecimal soma = BigDecimal.ZERO;
        BigDecimal min = valores.getFirst();
        BigDecimal max = valores.getFirst();

        for (BigDecimal valor : valores) {
            soma = soma.add(valor);
            if (valor.compareTo(min) < 0) min = valor;
            if (valor.compareTo(max) > 0) max = valor;
        }

        BigDecimal media = soma.divide(BigDecimal.valueOf(valores.size()), 2, RoundingMode.HALF_UP);

        return new StatisticsResponse(
                (long) valores.size(),
                soma,
                media,
                min,
                max
        );
    }

}
