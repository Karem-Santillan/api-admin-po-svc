package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatosCargoModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosCargoResponse extends ApiResponse {
    List<DatosCargoModel> cargos;
}
