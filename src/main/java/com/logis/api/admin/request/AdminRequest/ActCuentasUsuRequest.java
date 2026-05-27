package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.Admin.CuentasUsuRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActCuentasUsuRequest {
    private Integer  p_Id_Acceso_App;
    private List<CuentasUsuRequestModel> P_Arr_Cuentas_Usu;
    private String  p_Usuario;
    private String p_Modulo;
}
