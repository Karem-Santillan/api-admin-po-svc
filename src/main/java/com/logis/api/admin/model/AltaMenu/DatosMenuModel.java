package com.logis.api.admin.model.AltaMenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosMenuModel {
    private int id_menu;
    private String menu;
    private int status;
}
