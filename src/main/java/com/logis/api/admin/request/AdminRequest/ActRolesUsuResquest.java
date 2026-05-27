package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.Admin.RolesUsuRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActRolesUsuResquest {
    private Integer  p_Id_Acceso_App;
    private List<RolesUsuRequestModel> p_Arr_Roles;
    private String  p_Usuario;
    private String  p_Modulo;
}
