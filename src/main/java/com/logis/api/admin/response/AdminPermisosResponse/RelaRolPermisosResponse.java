package com.logis.api.admin.response.AdminPermisosResponse;

import com.logis.api.admin.model.AdminPermisos.RelaRolPermisosModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelaRolPermisosResponse extends ApiResponse {
    private List<RelaRolPermisosModel> relacionRol;
}
