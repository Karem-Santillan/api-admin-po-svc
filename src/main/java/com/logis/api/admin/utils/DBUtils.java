package com.logis.api.admin.utils;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.exception.LogContext;
import com.logis.api.admin.exception.StructuredLogger;
import com.logis.api.admin.response.ApiResponse;
import lombok.extern.log4j.Log4j2;

import java.sql.SQLException;
import java.sql.SQLTimeoutException;

@Log4j2
public class DBUtils {
    private static final String ERROR_SQL = "Error SQL: ";
    private static final String ERROR_08004 = "08004";
    public static final String ERROR_BD = "Error SQL al acceder a la base de datos";
    private static final String TIEMPO_ESPERA = "Se agotó el tiempo de espera. Por favor, reintenta la operación.";
    private static final String NO_PROCESA_INFO = "Actualmente no es posible procesar su solicitud. Por favor inténtelo nuevamente en unos minutos.";
    private static final String TIEMPO_AGOTADO = "Error por agotamiento del pool de conexiones.";


    public static void handleSQLException(DBResponse response, SQLException e,String endPoint) {
        StructuredLogger.error("Error:" + endPoint  + e.getMessage(),e);
        if (e instanceof SQLTimeoutException) {
            response.setMessageDB(TIEMPO_ESPERA);
            response.setCodeErrorDB(0);
            return;
        }
        if (e.getMessage() != null && (e.getMessage().contains("Connection is not available") || e.getMessage().contains("timed out"))) {
            response.setMessageDB(NO_PROCESA_INFO);
            response.setCodeErrorDB(0);
            return;
        }
        if (e.getErrorCode() == 2391) {
            response.setMessageDB(NO_PROCESA_INFO);
            response.setCodeErrorDB(0);
            return;
        }
        if (ERROR_08004.equals(e.getSQLState())) {
            response.setMessageDB(TIEMPO_AGOTADO);
            response.setCodeErrorDB(0);
            return;
        }

        response.setMessageDB(ERROR_SQL + e.getMessage());
        response.setCodeErrorDB(0);
    }

    //Si es 0 es Update e Insert y si es 1 Es consulta
    public static int validatorErrorBD(DBResponse response, int codeError, boolean condition, int tipoconsulta) {
        switch (codeError) {
            case 0:
                response.setCodeErrorDB(400);
                break;
            case 1:
                if(tipoconsulta == 1){
                    response.setCodeErrorDB(condition ? 200 : 204);
                }else{
                    response.setCodeErrorDB(201);
                }
                break;
            case 2 , 3:
                response.setCodeErrorDB(422);
                break;
            default:
                response.setCodeErrorDB(500);
                break;
        }
        return response.getCodeErrorDB();
    }

    public static void servicesError(ApiResponse response, Exception e, String services , String endPoint, long duration) {
        response.setCodeApi(500);
        response.setMessage("Ocurrió un error inesperado al consultar " + services);
        response.setStatus(false);
        LogContext.addService(endPoint , "JAVA", duration);
        StructuredLogger.error("Error en el Service: " +  e.getMessage(),e);
    }

    public static void levelLog (ApiResponse response ,String endPoint){
        if (response.getCodeApi() == 204 || response.getCodeApi() == 202 ) {
            StructuredLogger.warn("Consulta exitosa sin contenido: " + endPoint);
        } else if (response.getCodeApi() == 400 || response.getCodeApi() == 422) {
            StructuredLogger.warn(endPoint + ": " + response.getMessage());
        } else if(response.getCodeApi() == 200 || response.getCodeApi() == 201){
            StructuredLogger.info("Consulta exitosa: " + endPoint);
        }
    }

}
