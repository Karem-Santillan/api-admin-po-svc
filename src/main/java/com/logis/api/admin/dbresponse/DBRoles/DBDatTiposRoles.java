package com.logis.api.admin.dbresponse.DBRoles;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Roles.DatosTiposRolesModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatTiposRoles extends DBResponse {
    List<DatosTiposRolesModel> tiposRoles;
}
