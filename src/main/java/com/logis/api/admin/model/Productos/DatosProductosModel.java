package com.logis.api.admin.model.Productos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosProductosModel {
    private int id_producto;
    private String producto;
    private String titulo;
    private String descripcion;
    private int status;
}
