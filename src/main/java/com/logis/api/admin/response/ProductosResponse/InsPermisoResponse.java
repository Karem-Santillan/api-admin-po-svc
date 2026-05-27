package com.logis.api.admin.response.ProductosResponse;

import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsPermisoResponse extends ApiResponse {
    private int p_id_producto_generado;
}
