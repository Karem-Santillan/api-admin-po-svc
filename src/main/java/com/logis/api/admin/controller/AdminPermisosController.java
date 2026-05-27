package com.logis.api.admin.controller;


import com.logis.api.admin.request.AdminPermsosRequest.ActRelRolPermisoRequest;
import com.logis.api.admin.request.AdminPermsosRequest.RelaRolPermisosRequest;
import com.logis.api.admin.response.AdminPermisosResponse.RelaRolPermisosResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.impl.AdminPermisosServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/apiadmin")
@Tag(name = "Administrador ", description = "Administra los permisos de los usuarios")
public class AdminPermisosController {

    @Autowired
    private AdminPermisosServiceImpl adminPermisoService;

    /***
     * Endpoint que regresa el conjunto de datos de consulta del catálogo de permisos por rol
     * @param request
     * @return
     */
    @PostMapping(path = "/relRolPermisos" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RelaRolPermisosResponse> relRolPermisos (@RequestBody RelaRolPermisosRequest request){
        log.info("INICIA EL PROCESO DE BUSQUEDA DE RELACION ROL PERMISOS");
        log.info(request.toString());
        RelaRolPermisosResponse response = adminPermisoService.relRolPermisos(request);
        log.info("Response Proceso de busqueda de Relacion Rol Permisos" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Endpoint activa o desactiva el conjunto de permisos por rol nivel 3 Cargo
     * @param request
     * @return
     */
    @PostMapping(path = "/actRelRolPermiso", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>actRelRolPermiso(@RequestBody ActRelRolPermisoRequest request){
        log.info("INICIA EL PROCESO DE ACTUALIZACION DE RELACION ROL PERMISO");
        log.info(request.toString());
        ApiResponse response = adminPermisoService.actRelRolPermiso(request);
        log.info("Response Actualizacion de Relacion Rol Permiso:" + response.getMessage());
        return  new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));

    }


}
