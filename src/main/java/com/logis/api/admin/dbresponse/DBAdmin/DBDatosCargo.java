package com.logis.api.admin.dbresponse.DBAdmin;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Admin.DatosCargoModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosCargo extends DBResponse {
    List<DatosCargoModel> cargos;
}
