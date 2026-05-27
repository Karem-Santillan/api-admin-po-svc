package com.logis.api.admin.services;

import com.logis.api.admin.request.AdminPermsosRequest.ActRelRolPermisoRequest;
import com.logis.api.admin.request.AdminPermsosRequest.RelaRolPermisosRequest;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.response.AdminPermisosResponse.RelaRolPermisosResponse;
import com.logis.api.admin.response.AdminResponse.DatosModuloResponse;
import com.logis.api.admin.response.ApiResponse;

public interface AdminPermisosService {
    RelaRolPermisosResponse relRolPermisos(RelaRolPermisosRequest request);
    ApiResponse actRelRolPermiso(ActRelRolPermisoRequest request);
}
