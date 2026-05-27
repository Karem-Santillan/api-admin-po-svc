package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRelAccRolModel {
    private int id_acceso_app;
    private String usuario_app;
    private String nombre_usuario;
}
