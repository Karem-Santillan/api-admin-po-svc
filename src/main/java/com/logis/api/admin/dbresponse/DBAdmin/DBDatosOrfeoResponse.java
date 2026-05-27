package com.logis.api.admin.dbresponse.DBAdmin;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Admin.DatosOrfeoModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosOrfeoResponse extends DBResponse {
    private List<DatosOrfeoModel> datos;
}
