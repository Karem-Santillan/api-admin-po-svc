package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosOrfeoModel {
    private String usuario_orfeo;
    private String nombre;
    private String correo;
}
