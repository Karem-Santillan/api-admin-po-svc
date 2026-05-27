package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosPerfilModel {
    private int id_Perfil;
    private String perfil;
    private int activo;
}
