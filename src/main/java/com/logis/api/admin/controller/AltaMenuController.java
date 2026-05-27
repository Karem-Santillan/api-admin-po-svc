package com.logis.api.admin.controller;

import com.logis.api.admin.request.AltaMenuRequest.*;
import com.logis.api.admin.response.AltaMenuResponse.DatosDetMenuResponse;
import com.logis.api.admin.response.AltaMenuResponse.DatosMenuResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.impl.AltaMenuServiceImpl;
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
public class AltaMenuController {
    @Autowired
    private AltaMenuServiceImpl altaMenuService;

    /**
     *
     *Endpoint que muestra los datos del menú de administrador
     * @param request
     * @return
     */
    @PostMapping(path = "/datosMenu" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosMenuResponse>datosMenu(@RequestBody DatosMenuRequest request){
        log.info("INICIA PROCESO DE DATOS MENU");
        log.info(request.toString());
        DatosMenuResponse response = altaMenuService.datosMenu(request);
        log.info("Response Datos Menu: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Endpoint que muestra los datos del detalle de las opciones por menú
     * @param request
     * @return
     */
    @PostMapping(path = "/datosDetMenu" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosDetMenuResponse>datosDetMenu(@RequestBody DatosMenuRequest request){
        log.info("INICIA PROCESO DE DATOS MENU");
        log.info(request.toString());
        DatosDetMenuResponse response = altaMenuService.datosDetMenu(request);
        log.info("Response Datos Menu: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Endpoint inserta menu y su detalle, inserta Rol Cargo y asocia menu con el rol generado
     * @param request
     * @return
     */
    @PostMapping(path = "/insertarMenu" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>insertarMenu(@RequestBody InsertarMenuRequest request){
        log.info("INICIA PROCESO DE AGREGAR MENU ROL");
        log.info(request.toString());
        ApiResponse response = altaMenuService.insertarMenu(request);
        log.info("Response Agregar Menu : " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     */
    @PostMapping(path = "/insMenu" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>insMenu(@RequestBody InsMenuRequest request){
        log.info("INICIA EL PROCESO DE AGREGAR MENU");
        log.info(request.toString());
        ApiResponse response = altaMenuService.insMenu(request);
        log.info("Response Agregar Menu : " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * Endpoint actualiza menu
     * @param request
     * @return
     */
    @PostMapping(path = "/actMenu" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>actMenu(@RequestBody ActMenuRequest request){
        log.info("INICIA EL PROCESO DE ACTUALIZAR MENU");
        log.info(request.toString());
        ApiResponse response = altaMenuService.actMenu(request);
        log.info("Response Actualizar Menu : " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *  Endpoint que  inserta el  detalle al menu
     * @param request
     * @return
     */
    @PostMapping(path = "/insDetMenu" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>insDetMenu(@RequestBody InsDetMenuRequest request){
        log.info("INICIA EL PROCESO DE AGREGAR DETALLE DEL MENU");
        log.info(request.toString());
        ApiResponse response = altaMenuService.insDetMenu(request);
        log.info("Response Agregar Detalle del  Menu : " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }




}
