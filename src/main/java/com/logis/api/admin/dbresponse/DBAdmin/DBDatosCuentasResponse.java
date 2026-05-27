package com.logis.api.admin.dbresponse.DBAdmin;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Admin.DatosCuentasModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DBDatosCuentasResponse extends DBResponse {
    List<DatosCuentasModel> datosCuentas;
}
