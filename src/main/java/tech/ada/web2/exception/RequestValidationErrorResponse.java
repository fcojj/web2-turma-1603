package tech.ada.web2.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequestValidationErrorResponse {
    private int status;
    List<FieldErrorMessage> errors;
}
