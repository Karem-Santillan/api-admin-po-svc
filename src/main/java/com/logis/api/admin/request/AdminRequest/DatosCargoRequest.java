package com.logis.api.admin.request.AdminRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosCargoRequest {
    private Integer p_Id_Acceso_App;
    private Integer idModulo;
}
