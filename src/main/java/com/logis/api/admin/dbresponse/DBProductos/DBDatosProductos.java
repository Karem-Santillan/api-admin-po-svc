package com.logis.api.admin.dbresponse.DBProductos;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Productos.DatosProductosModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosProductos extends DBResponse {
    List<DatosProductosModel> productos;
}
