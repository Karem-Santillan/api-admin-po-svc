package com.logis.api.admin.request.AltaMenuRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActMenuRequest {
    private Integer p_id_menu;
    private String p_menu;
    private Integer p_status;
    private String p_Usuario;
    private String p_modulo;
}
