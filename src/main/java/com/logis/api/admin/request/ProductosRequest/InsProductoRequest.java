package com.logis.api.admin.request.ProductosRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsProductoRequest {
    private String p_producto;
    private String p_titulo;
    private String p_descripcion;
    private String p_usuario;
    private String p_modulo;
}
