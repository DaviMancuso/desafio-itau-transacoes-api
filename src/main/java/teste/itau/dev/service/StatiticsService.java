package teste.itau.dev.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import teste.itau.dev.dto.response.StatisticsResponse;
import teste.itau.dev.repository.TransactionRepository;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;

@Service
@RequiredArgsConstructor
public class StatiticsService {
    private final TransactionRepository transactionRepository;

    @Value("${estatistica.intervalo-segundos:60}")
    private long intervaloSegundos;

    public StatisticsResponse calcular() {
        OffsetDateTime dateTime = OffsetDateTime.now().minusSeconds(intervaloSegundos);

        DoubleSummaryStatistics doubleSummaryStatistics =
                transactionRepository.FindSince(dateTime).stream()
                        .mapToDouble(t -> t.getAmount().doubleValue())
                         .summaryStatistics();

        if (doubleSummaryStatistics.getCount() == 0) {
            return new StatisticsResponse(0L,0.0,0.0,0.0,0.0);
        }
        return new StatisticsResponse(
                doubleSummaryStatistics.getCount(),
                doubleSummaryStatistics.getSum(),
                doubleSummaryStatistics.getAverage(),
                doubleSummaryStatistics.getMin(),
                doubleSummaryStatistics.getMax()
        );
    }

}
