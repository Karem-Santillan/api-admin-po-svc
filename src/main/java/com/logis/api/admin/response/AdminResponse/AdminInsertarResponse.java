package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdminInsertarResponse extends ApiResponse {
    private Integer p_Id_Acceso_App;
}
