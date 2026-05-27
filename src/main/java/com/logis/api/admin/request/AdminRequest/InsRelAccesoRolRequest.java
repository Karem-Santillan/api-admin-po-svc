package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.AltaRelAccesoRol.RelAccesoRolRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsRelAccesoRolRequest {
    private Integer p_id_acceso;
    private Integer p_id_rol;
    List<RelAccesoRolRequestModel> p_Arr_Rel_Acceso_Rol;
    private String p_Usuario;
    private String p_modulo;
}
