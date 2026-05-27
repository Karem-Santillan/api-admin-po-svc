package com.logis.api.admin.response.AltaMenuResponse;

import com.logis.api.admin.model.AltaMenu.DatosDetMenuModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosDetMenuResponse extends ApiResponse {
    List<DatosDetMenuModel> detMenu;
}
