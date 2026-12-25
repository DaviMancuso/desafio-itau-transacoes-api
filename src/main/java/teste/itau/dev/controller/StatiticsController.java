package teste.itau.dev.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import teste.itau.dev.dto.response.StatisticsResponse;
import teste.itau.dev.service.StatiticsService;

@RestController
@RequestMapping("/estatistica")
@RequiredArgsConstructor
public class StatiticsController {
    private final StatiticsService statiticsService;

    @GetMapping
    public ResponseEntity<StatisticsResponse> estatisticas() {
        return ResponseEntity.ok(statiticsService.calcular());
    }
}
