package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatosRelAccRolModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosRelAccRolResponse extends ApiResponse {
    List<DatosRelAccRolModel> datosRelAccRol;
}
