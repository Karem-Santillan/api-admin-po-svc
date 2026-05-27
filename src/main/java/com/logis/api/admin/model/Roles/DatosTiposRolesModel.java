package com.logis.api.admin.model.Roles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosTiposRolesModel {
    private int id_tipo_rol;
    private String descripcion;
    private int status;
}
