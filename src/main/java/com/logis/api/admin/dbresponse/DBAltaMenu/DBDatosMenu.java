package com.logis.api.admin.dbresponse.DBAltaMenu;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.AltaMenu.DatosMenuModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosMenu extends DBResponse {
    List<DatosMenuModel> datosMenu;
}
