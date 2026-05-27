package com.logis.api.admin.request.AdminPermsosRequest;

import com.logis.api.admin.model.AdminPermisos.RelRolPermisoRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActRelRolPermisoRequest {
    private Integer  p_id_Rol;
    private List<RelRolPermisoRequestModel> p_Arr_Permisos;
    private String  p_Usuario;
    private String  p_Modulo;
}
