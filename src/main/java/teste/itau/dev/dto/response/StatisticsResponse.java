package teste.itau.dev.dto.response;

import java.math.BigDecimal;

public record StatisticsResponse(
        Long count,
        BigDecimal sum,
        BigDecimal avg,
        BigDecimal min,
        BigDecimal max
) {}
