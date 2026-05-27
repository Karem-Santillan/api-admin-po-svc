package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.Admin.RolesRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InsAccesoRequest {
    private  String p_Usuario_App;
    private  String p_Nombre_Usuario;
    private  String p_Correo;
    private  Integer p_Id_Perfil;
    private List<RolesRequestModel> p_Arr_Roles;
    private  String p_Id_Cliente;
    private Integer p_Id_Remitente;
    private  String p_Id_Orfeo;
    private  String p_Usuario;
    private  String p_Modulo;
    private Integer p_Id_Acceso_Padre;
}
