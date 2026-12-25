package teste.itau.dev.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import teste.itau.dev.dto.request.TransactionRequest;
import teste.itau.dev.service.TransactionsService;

@RestController
@RequestMapping("/transacao")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionsService transactionsService;

    //POST

    @PostMapping
    public ResponseEntity<Void> create( @Valid @RequestBody TransactionRequest request) {
        transactionsService.salvar(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // DELETE
    @DeleteMapping
    public ResponseEntity<Void> delete() {
        transactionsService.deletar();
        return ResponseEntity.ok().build();
    }
}
