package com.logis.api.admin.dbresponse.DBProductos;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Productos.DatPerProdModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatPermisosProducto extends DBResponse {
    List<DatPerProdModel> permisos_productos;
}
