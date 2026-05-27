package com.logis.api.admin.services;

import com.logis.api.admin.request.AltaMenuRequest.*;
import com.logis.api.admin.response.AltaMenuResponse.DatosDetMenuResponse;
import com.logis.api.admin.response.AltaMenuResponse.DatosMenuResponse;
import com.logis.api.admin.response.ApiResponse;

public interface AltaMenuService {

    DatosMenuResponse datosMenu(DatosMenuRequest request);
    DatosDetMenuResponse datosDetMenu(DatosMenuRequest request);
    ApiResponse insertarMenu(InsertarMenuRequest request);
    ApiResponse insMenu(InsMenuRequest request);
    ApiResponse actMenu(ActMenuRequest request);
    ApiResponse insDetMenu(InsDetMenuRequest request);
}
