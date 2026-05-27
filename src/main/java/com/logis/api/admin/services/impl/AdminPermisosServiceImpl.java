package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.DBAdminPermisos.DBRelRolPermisos;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosModulo;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.repositories.AdminPermisosRepo;
import com.logis.api.admin.request.AdminPermsosRequest.ActRelRolPermisoRequest;
import com.logis.api.admin.request.AdminPermsosRequest.RelaRolPermisosRequest;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.response.AdminPermisosResponse.RelaRolPermisosResponse;
import com.logis.api.admin.response.AdminResponse.DatosModuloResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.AdminPermisosService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class AdminPermisosServiceImpl implements AdminPermisosService {
    @Autowired
    private AdminPermisosRepo adminPermisos;

    public RelaRolPermisosResponse relRolPermisos(RelaRolPermisosRequest request){
        RelaRolPermisosResponse response = new RelaRolPermisosResponse();
        try {
            DBRelRolPermisos datosRol = adminPermisos.relRolPermisos(request);
            if(datosRol.getCodeErrorDB() == 1){
                if(datosRol.getRelacionRol().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosRol.getMessageDB());
                    response.setRelacionRol(datosRol.getRelacionRol());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosRol.getMessageDB());
                    response.setRelacionRol(datosRol.getRelacionRol());
                }
            }else if (datosRol.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosRol.getMessageDB());
                response.setRelacionRol(datosRol.getRelacionRol());
            } else if (datosRol.getCodeErrorDB() == 2 || datosRol.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosRol.getMessageDB());
                response.setRelacionRol(datosRol.getRelacionRol());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse actRelRolPermiso(ActRelRolPermisoRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse listado = adminPermisos.actRelRolPermiso(request);
            if(listado.getCodeErrorDB() == 1){
                response.setStatus(true);
                response.setCodeApi(201);
                response.setMessage(listado.getMessageDB());
            }else if(listado.getCodeErrorDB() == 0){
                response.setStatus(false);
                response.setCodeApi(400);
                response.setMessage(listado.getMessageDB());
            } else if (listado.getCodeErrorDB() == 2 || listado.getCodeErrorDB() == 3) {
                response.setStatus(false);
                response.setCodeApi(205);
                response.setMessage(listado.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }
}
