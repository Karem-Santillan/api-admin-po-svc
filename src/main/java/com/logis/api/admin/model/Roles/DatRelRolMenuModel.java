package com.logis.api.admin.model.Roles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatRelRolMenuModel {
    private int id_Rol;
    private String rol;
    private int id_Menu;
    private String menu;
    private int status;
}
