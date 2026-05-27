package com.logis.api.admin.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogData {
    private String fecha;
    private String Level;
    private String Mensaje;
    private List<ServiceLog> servicios;
    private long TiempoTotal;
}
