package com.logis.api.admin.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceLog {
    private String servicio;
    private String Sistema;
    private long Tiempo;
}
