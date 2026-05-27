package com.logis.api.admin.controller;

import com.logis.api.admin.request.RolesRequest.*;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.RolesResponse.*;
import com.logis.api.admin.services.impl.RolesServiceImpl;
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
public class RolesController {
    @Autowired
    private RolesServiceImpl rolesService;

    /**
     *  Endpoint que muestra los roles  en general(pantallas)
     * @param request
     * @return
     */
    @PostMapping(path = "/datosRolesGral" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosRolesGralResponse> datosRolesGral(@RequestBody DatosRolesGralRequest request){
        log.info("INICIA PROCESO DE OBTENCION DE DATOS GRAL");
        log.info(request.toString());
        DatosRolesGralResponse response = rolesService.datosRolesGral(request);
        log.info("Response Datos Roles Gral: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * Endpoint que muestra tipos de roles y jerarquia
     * @param request
     * @return
     */
    @PostMapping(path = "/datTiposRoles" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatTiposRolesResponse> datTiposRoles(@RequestBody DatTiposRolesRequest request){
        log.info("INICIA PROCESO DE OBTENCION DE DATOS TIPOS ROLES");
        log.info(request.toString());
        DatTiposRolesResponse response = rolesService.datTiposRoles(request);
        log.info("Response Datos Tipos Roles: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }


    /**
     *  Endpoint inserta Roles
     * @param request
     * @return
     */
    @PostMapping(path = "/insertaRoles" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<InsertaRolesResponse> insertaRoles(@RequestBody InsertaRolesRequest request){
        log.info("INICIA PROCESO DE INSERTAR ROLES");
        log.info(request.toString());
        InsertaRolesResponse response = rolesService.insertaRoles(request);
        log.info("Response Insertar Roles: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * Endpoint ingresa nuevo rol a su jerarquia
     * @param request
     * @return
     */
    @PostMapping(path = "/insRolesJerarquia", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<InsRolesJerarResponse>insRolesJerarquia(@RequestBody InsRolesJerarRequest request){
        log.info("INICIA EL PROCESO DE INSERTAR ROLES JERARQUIA");
        log.info(request.toString());
        InsRolesJerarResponse response = rolesService.insRolesJerarquia(request);
        log.info("Response Roles Jerarquia:" + response.getMessage());
        return  new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));

    }

    /**
     * Endpoint ue regresara los menús asociados al rol
     * @param request
     * @return
     */
    @PostMapping(path = "/datRelRolMenu", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatRelRolMenuResponse>datRelRolMenu(@RequestBody DatRelRolMenuRequest request){
        log.info("INICIA EL PROCESO DE OBTENCION DATOS RELACION ROL MENU");
        log.info(request.toString());
        DatRelRolMenuResponse response = rolesService.datRelRolMenu(request);
        log.info("Response Relacion Rol Menu:" + response.getMessage());
        return  new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));

    }

    /**
     *
     * Endpoint inserta la relación del rol con un Menú.
     * @param request
     * @return
     */
    @PostMapping(path = "/insRelRolMenu", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>insRelRolMenu(@RequestBody InsRelRolMenuRequest request){
        log.info("INICIA EL PROCESO DE INSERTAR DATOS RELACION ROL MENU");
        log.info(request.toString());
        ApiResponse response = rolesService.insRelRolMenu(request);
        log.info("Response Relacion Rol Menu:" + response.getMessage());
        return  new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

}
