package com.logis.api.admin.response.RolesResponse;

import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsRolesJerarResponse extends ApiResponse {
    private int p_id_rol_jer_generado;
}
