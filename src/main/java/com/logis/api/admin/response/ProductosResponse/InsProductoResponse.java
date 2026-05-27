package com.logis.api.admin.response.ProductosResponse;

import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsProductoResponse extends ApiResponse {
    private Integer p_id_producto_generado;
}
