package com.logis.api.admin.model.AdminPermisos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosRolesPerModel {
    private int id_Rol;
    private String rol;
    private String descripcion;
}
