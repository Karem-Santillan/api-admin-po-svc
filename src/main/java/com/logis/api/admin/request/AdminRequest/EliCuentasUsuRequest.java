package com.logis.api.admin.request.AdminRequest;

import com.logis.api.admin.model.Admin.EliCuentasUsuRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EliCuentasUsuRequest {
    private Integer p_Id_Acceso_App;
    private List<EliCuentasUsuRequestModel> p_Arr_EliCuentas_Usu;
    private String p_Usuario;
    private String p_Modulo;
}
