package com.logis.api.admin.request.RolesRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsertaRolesRequest {
    private String p_rol;
    private Integer p_id_tipo_rol;
    private String p_usuario;
    private String p_modulo;
}
