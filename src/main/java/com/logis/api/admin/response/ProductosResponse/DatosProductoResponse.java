package com.logis.api.admin.response.ProductosResponse;

import com.logis.api.admin.model.Productos.DatosProductosModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosProductoResponse extends ApiResponse {
    List<DatosProductosModel> productos;
}
