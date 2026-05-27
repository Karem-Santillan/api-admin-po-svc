package com.logis.api.admin.dbresponse.DBRoles;

import com.logis.api.admin.dbresponse.DBResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBInsertaRoles extends DBResponse {
    private int p_id_rol_generado;
}
