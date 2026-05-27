package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.Admin.EliminarRolesRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EliminarRolesUsuRequest {
    private Integer  p_Id_Acceso_App;
    private List<EliminarRolesRequestModel> p_Arr_Roles;
    private String p_Usuario;
    private String p_Modulo;
}
