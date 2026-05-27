package com.logis.api.admin.request.AltaMenuRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsDetMenuRequest {
    private Integer p_id_menu;
    private Integer p_id_producto;
    private String p_tipo_menu;
    private Integer p_id_det_menu;
    private String p_Usuario;
    private String p_modulo;
}
