package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdminModel {
    private int id_Acceso;
    private String usuario;
    private String nombre_Usuario;
    private String vigencia;
    private String correo_Electronico;
    private String perfil;
    private String estatus;
    private String id_Orfeo;
    private Integer rol_Clientes;
}
