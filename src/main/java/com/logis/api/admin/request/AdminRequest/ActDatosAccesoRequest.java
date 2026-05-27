package com.logis.api.admin.request.AdminRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class ActDatosAccesoRequest {
    private Integer p_Id_Acceso_ADM;
    private Integer p_Id_Acceso_App;
    private String p_Usuario_App;
    private String p_Nombre_Usuario;
    private String p_Correo;
    private String p_Id_Orfeo;
    private Integer p_Id_Acceso_Padre;
    private Integer p_id_remitente;
    private String p_Usuario;
    private String p_Modulo;
}
