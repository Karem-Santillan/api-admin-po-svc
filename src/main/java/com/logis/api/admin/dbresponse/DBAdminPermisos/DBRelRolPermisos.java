package com.logis.api.admin.dbresponse.DBAdminPermisos;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.AdminPermisos.RelaRolPermisosModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBRelRolPermisos extends DBResponse {
    private List<RelaRolPermisosModel> relacionRol;
}
