package com.logis.api.admin.request.AdminRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRolesResquest {
    private Integer p_Id_Acceso_App;
    private Integer p_Id_Perfil;
}
