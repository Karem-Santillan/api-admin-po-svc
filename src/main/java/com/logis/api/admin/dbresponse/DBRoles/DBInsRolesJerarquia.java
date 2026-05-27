package com.logis.api.admin.dbresponse.DBRoles;

import com.logis.api.admin.dbresponse.DBResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DBInsRolesJerarquia extends DBResponse {
    private int p_id_rol_jer_generado;
}
