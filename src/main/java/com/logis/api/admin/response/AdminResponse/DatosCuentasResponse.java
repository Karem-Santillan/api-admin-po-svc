package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatosCuentasModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosCuentasResponse extends ApiResponse {
    List<DatosCuentasModel> datosCuentas;
}
