package com.logis.api.admin.request.ProductosRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsPermisoRequest {
    private Integer p_id_tipo_per;
    private Integer p_id_producto;
    private String p_usuario;
    private String p_modulo;
}
