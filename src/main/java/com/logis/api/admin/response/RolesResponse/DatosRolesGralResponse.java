package com.logis.api.admin.response.RolesResponse;

import com.logis.api.admin.model.Roles.DatosRolesGralModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRolesGralResponse extends ApiResponse {
    List<DatosRolesGralModel> rolesGral;
}
