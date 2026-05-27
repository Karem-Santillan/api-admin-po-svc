package com.logis.api.admin.response.AltaMenuResponse;

import com.logis.api.admin.model.AltaMenu.DatosMenuModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosMenuResponse extends ApiResponse {
    List<DatosMenuModel> datosMenu;
}
