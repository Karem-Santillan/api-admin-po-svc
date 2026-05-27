package com.logis.api.admin.dbresponse.DBAltaMenu;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.AltaMenu.DatosDetMenuModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBDatosDetMenu extends DBResponse {
    List<DatosDetMenuModel> detMenu;
}
