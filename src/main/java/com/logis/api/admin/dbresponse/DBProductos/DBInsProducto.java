package com.logis.api.admin.dbresponse.DBProductos;

import com.logis.api.admin.dbresponse.DBResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBInsProducto extends DBResponse {
    private Integer p_id_producto_generado;
}
