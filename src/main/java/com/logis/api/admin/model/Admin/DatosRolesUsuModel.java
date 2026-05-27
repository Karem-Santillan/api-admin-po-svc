package com.logis.api.admin.model.Admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRolesUsuModel {
    private Integer idRolPortal;
    private String rolPorta;
    private Integer idRolModulo;
    private String rolModulo;
    private Integer idRolCargo;
    private String rolCargo;
}
