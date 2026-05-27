package com.logis.api.admin.request.RolesRequest;


import com.logis.api.admin.model.Roles.RolHijoRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsRolesJerarRequest {
    private Integer p_id_rol_padre;
    private List<RolHijoRequestModel> p_Arr_Rol_Hijo;
    private String  p_Usuario;
    private String  p_Modulo;

}
