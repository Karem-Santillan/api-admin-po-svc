package com.logis.api.admin.response.RolesResponse;

import com.logis.api.admin.model.Roles.DatosTiposRolesModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatTiposRolesResponse extends ApiResponse {
    List<DatosTiposRolesModel> tiposRoles;
}
