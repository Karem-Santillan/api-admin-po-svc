package com.logis.api.admin.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StructuredLogger {

    private static final Logger log = LoggerFactory.getLogger(StructuredLogger.class);
    private static final ObjectMapper mapper = new ObjectMapper();


    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss,SSS");

    private static final String SERVICE_NAME = "api-facturacion-ps-svc";

    public static void info(String message) {
        write("INFO", message, null);
    }

    public static void warn(String message) {
        write("WARN", message, null);
    }

    public static void error(String message, Exception ex) {
        String errorInfo = "";

        if (ex != null && ex.getStackTrace().length > 0) {
            StackTraceElement e = ex.getStackTrace()[0];

            errorInfo = String.format(
                    " [%s @ %s:%d in %s]",
                    ex.getClass().getSimpleName(),
                    e.getFileName(),
                    e.getLineNumber(),
                    e.getMethodName()
            );
        }

        write("ERROR", message + errorInfo, ex);
    }

    private static void write(String level, String message, Exception ex) {

        try {

            long totalTime = System.currentTimeMillis() - LogContext.getStartTime();


            String formattedMessage = String.format(
                    "[uid=%s] [%s] %s",
                    LogContext.getUid(),
                    SERVICE_NAME,
                    message
            );

            LogData data = new LogData();
            data.setFecha(LocalDateTime.now().format(DATE_FORMAT));
            data.setLevel(level);
            data.setMensaje(formattedMessage);
            data.setServicios(LogContext.getServices());
            data.setTiempoTotal(totalTime);

            LogEvent event = new LogEvent(data);

            String json = mapper.writeValueAsString(event);


            switch (level) {
                case "ERROR":
                    log.error(json);
                    break;
                case "WARN":
                    log.warn(json);
                    break;
                default:
                    log.info(json);
            }


        } catch (Exception e) {
            log.error("Error serializando log", e);
        }
    }
}
