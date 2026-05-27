package com.logis.api.admin.model.Roles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRolesGralModel {
    private int id_rol;
    private String rol;
    private int id_tipo_rol;
    private String descripcion;
    private int status;
}
