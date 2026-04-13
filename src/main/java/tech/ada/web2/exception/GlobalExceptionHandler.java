package tech.ada.web2.exception;


import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ResponseEntity<RequestValidationErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

        List<FieldErrorMessage> errors = ex.getBindingResult().getFieldErrors().stream().map(error -> new FieldErrorMessage(
                error.getField(),
                error.getDefaultMessage()
        )).toList();

        var status = ex.getBody().getStatus();

        return ResponseEntity.badRequest().body(new RequestValidationErrorResponse(status, errors));
    }

    @ExceptionHandler({DataIntegrityViolationException.class})
    public ResponseEntity<SimplesErroResponse> handleSQLException(DataIntegrityViolationException ex){
        return ResponseEntity.badRequest().body(new SimplesErroResponse(400, "Ocorreu um erro ao processar a requisição. Verifique os dados enviados e tente novamente."));
    }

}
