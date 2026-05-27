package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatosRolesUsuModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRolesUsuResponse extends ApiResponse {
    List<DatosRolesUsuModel> datosRoles;
}
