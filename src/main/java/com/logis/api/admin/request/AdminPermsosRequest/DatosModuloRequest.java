package com.logis.api.admin.request.AdminPermsosRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosModuloRequest {
    private Integer p_Id_Acceso_App;
    private Integer idPortal;
}
