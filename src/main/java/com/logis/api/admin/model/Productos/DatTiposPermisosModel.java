package com.logis.api.admin.model.Productos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DatTiposPermisosModel {
    private int id_tipo_permiso;
    private String descripcion;
    private int status;
}
