package com.logis.api.admin.exception;

import com.logis.api.admin.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.async.AsyncRequestNotUsableException;
import org.springframework.web.util.DisconnectedClientHelper;

@ControllerAdvice
@Log4j2
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse> handleJsonError(
            HttpMessageNotReadableException ex,
            HttpServletRequest request
    ) {

        String endpoint = request.getRequestURI();
        String uuid = request.getHeader("x-uuid");

        LogContext.init(uuid);

        LogContext.addService("Error de Json en:" + endpoint , "Excepciones", 0);

        ApiResponse response = new ApiResponse();
        response.setStatus(false);
        response.setCodeApi(400);
        response.setMessage("Error en el formato de la petición");

        StructuredLogger.error("Error en el formato JSON en %s: " +  ex.getMessage(),ex);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AsyncRequestNotUsableException.class)
    public void handleClientDisconnect(AsyncRequestNotUsableException ex) {
        if (DisconnectedClientHelper.isClientDisconnectedException(ex)) {
            log.warn("Error: Conexión con el cliente perdida");
        } else {
            log.error("Error inesperado al escribir la respuesta", ex);
        }
    }
}
