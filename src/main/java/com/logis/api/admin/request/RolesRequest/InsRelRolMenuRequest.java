package com.logis.api.admin.request.RolesRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsRelRolMenuRequest {
    private Integer p_id_rol;
    private Integer p_id_menu;
    private String p_usuario;
    private String p_modulo;
}
