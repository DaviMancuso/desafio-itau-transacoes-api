package teste.itau.dev.dto.response;

public record StatisticsResponse(
        Long count,
        Double sum,
        Double avg,
        Double min,
        Double max
) {}
