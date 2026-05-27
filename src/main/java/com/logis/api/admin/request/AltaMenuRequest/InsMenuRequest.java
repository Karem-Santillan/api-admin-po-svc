package com.logis.api.admin.request.AltaMenuRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsMenuRequest {
    private String p_menu;
    private String p_Usuario;
    private String p_modulo;
}
