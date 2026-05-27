package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatosUsuarioModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosUsuarioResponse extends ApiResponse {
    List<DatosUsuarioModel> datosUsuario;
}
