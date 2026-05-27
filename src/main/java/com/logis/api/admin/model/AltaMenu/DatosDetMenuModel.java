package com.logis.api.admin.model.AltaMenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosDetMenuModel {
    private int id_opcion;
    private String opcion;
    private String tipo;
    private int nivel;
    private int orden;
    private int menu_padre;
    private int status;
}
