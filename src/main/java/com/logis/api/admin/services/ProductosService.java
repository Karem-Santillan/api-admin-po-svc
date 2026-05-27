package com.logis.api.admin.services;

import com.logis.api.admin.request.ProductosRequest.*;
import com.logis.api.admin.response.ProductosResponse.*;

public interface ProductosService {

    DatosProductoResponse datosProductos(DatosProductoRequest request);
    InsProductoResponse insProductos(InsProductoRequest request);
    DatPerProdResponse datPermisosProd(DatPerProdRequest request);
    DaTiposPermiResponse daTiposPermisos(DaTiposPermiRequest request);
    InsPermisoResponse insPermisos(InsPermisoRequest request);
}
