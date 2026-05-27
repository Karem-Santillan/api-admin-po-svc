package com.logis.api.admin.model.AdminPermisos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelaRolPermisosModel {
    private int id_Permiso;
    private String permiso;
    private int status;
}
