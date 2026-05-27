package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosUsuarioModel {
    private String usarioApp;
    private String nombreUsuario;
    private String correo;
    private Integer idPerfil;
    private Integer idOrfeo;
    private Integer idAccesoAsigando;
    private Integer remitente;

}
