package com.logis.api.admin.request.AdminRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BloqueoAccesoRequest {
    private Integer p_Id_Acceso_App;
    private String p_Usuario;
    private String p_Modulo;
}
