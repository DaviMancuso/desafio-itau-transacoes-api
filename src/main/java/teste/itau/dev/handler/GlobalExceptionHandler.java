package teste.itau.dev.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import teste.itau.dev.exception.BusinessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Falhou alguma validação do DTO (@NotNull, @PositiveOrZero, @PastOrPresent)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Void>  handleValidationException(
            MethodArgumentNotValidException ex) {
        return ResponseEntity.status(422).build();
    }

    // JSON malformado ou ilegível
    @ExceptionHandler(HttpMessageConversionException.class)
    public ResponseEntity<Void> handleMessageException(
            HttpMessageConversionException ex) {
        return ResponseEntity.badRequest().build();
    }

    // Regras de negócio futuras, se aparecerem
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Void> handleBusinessException(
            BusinessException ex) {
        return ResponseEntity.status(422).build();
    }
}
