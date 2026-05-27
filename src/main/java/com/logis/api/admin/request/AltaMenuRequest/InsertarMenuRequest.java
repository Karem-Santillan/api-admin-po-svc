package com.logis.api.admin.request.AltaMenuRequest;

import com.logis.api.admin.model.AltaMenu.DatMenuRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsertarMenuRequest {
    private String p_menu;
    List<DatMenuRequestModel> p_Arr_Opciones;
    private String p_Usuario;
    private String p_modulo;
}
