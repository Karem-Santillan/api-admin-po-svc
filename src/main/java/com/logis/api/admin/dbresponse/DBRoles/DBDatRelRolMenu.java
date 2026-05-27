package com.logis.api.admin.dbresponse.DBRoles;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Roles.DatRelRolMenuModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatRelRolMenu extends DBResponse {
    List<DatRelRolMenuModel> datosRelMenu;
}
