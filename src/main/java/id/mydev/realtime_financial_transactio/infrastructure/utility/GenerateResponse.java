package id.mydev.realtime_financial_transactio.infrastructure.utility;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.mydev.realtime_financial_transactio.framework.dto.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import java.io.IOException;

public class GenerateResponse {
    public static ResponseEntity<?> response(Integer code, String message, Object data) throws IOException {
        return new ResponseEntity<>(new ObjectMapper().writeValueAsString(new Response(code, message, data)), Helper.CONFIG_MAP.get(code));
    }

    public static ResponseEntity<?> validationResponse(BindingResult bindingResult) throws IOException {
        StringBuilder errorMessages = new StringBuilder();
        bindingResult.getAllErrors().forEach(error ->
                errorMessages.append(error.getDefaultMessage()).append(", ")
        );
        String finalErrorMessage = errorMessages.substring(0, errorMessages.length() - 2);
        return GenerateResponse.response(400, finalErrorMessage, null);
    }
}
