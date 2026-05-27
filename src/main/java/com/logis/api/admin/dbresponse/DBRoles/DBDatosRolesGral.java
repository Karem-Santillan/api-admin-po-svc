package com.logis.api.admin.dbresponse.DBRoles;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Roles.DatosRolesGralModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosRolesGral extends DBResponse {
    List<DatosRolesGralModel> rolesGral;
}
