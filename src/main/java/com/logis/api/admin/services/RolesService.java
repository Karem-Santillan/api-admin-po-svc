package com.logis.api.admin.services;

import com.logis.api.admin.request.RolesRequest.*;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.RolesResponse.*;

public interface RolesService {

    DatosRolesGralResponse datosRolesGral (DatosRolesGralRequest request);
    DatTiposRolesResponse datTiposRoles(DatTiposRolesRequest request);
    InsertaRolesResponse insertaRoles(InsertaRolesRequest request);
    InsRolesJerarResponse insRolesJerarquia(InsRolesJerarRequest request);
    DatRelRolMenuResponse datRelRolMenu(DatRelRolMenuRequest request );
    ApiResponse insRelRolMenu(InsRelRolMenuRequest request);
}
