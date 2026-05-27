package com.logis.api.admin.request.AdminRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRelRolRequest {
    private Integer p_id_rol;
    private Integer p_id_acceso;
    private Integer p_modalidad;
}
