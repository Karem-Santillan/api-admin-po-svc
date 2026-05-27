package com.logis.api.admin.dbresponse.DBProductos;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Productos.DatTiposPermisosModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDaTiposPermisos extends DBResponse {
    List<DatTiposPermisosModel> tipos_Permisos;
}
