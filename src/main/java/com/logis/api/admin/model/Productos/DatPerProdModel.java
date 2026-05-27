package com.logis.api.admin.model.Productos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatPerProdModel {
    private int id_permiso;
    private String permiso;
    private int id_tipo_permiso;
    private String desc_tipo_permiso;
    private int id_producto;
    private String producto;
    private int status;
}
