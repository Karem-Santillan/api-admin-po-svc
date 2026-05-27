package com.logis.api.admin.controller;

import com.logis.api.admin.request.ProductosRequest.*;
import com.logis.api.admin.response.ProductosResponse.*;
import com.logis.api.admin.services.impl.ProductosServiceImpl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Log4j2
@RequestMapping("/apiadmin")

public class ProductosController {
    @Autowired
    private ProductosServiceImpl productosService;

    /**
     * Endpoint que muestra los productos (pantallas)
     * @param request
     * @return
     */
    @PostMapping(path = "/datosProductos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosProductoResponse> datosProductos(@RequestBody DatosProductoRequest request){
        log.info("INICIA PROCESO DE DATOS PRODUCTOS");
        log.info(request.toString());
        DatosProductoResponse response = productosService.datosProductos(request);
        log.info("Response Datos Productos:" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Endpoint inserta Productos (pantallas web)
     * @param request
     * @return
     */
    @PostMapping(path = "/insProductos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<InsProductoResponse> insProductos(@RequestBody InsProductoRequest request){
        log.info("INICIA PROCESO DE INSERTAR PRODUCTOS");
        log.info(request.toString());
        InsProductoResponse response = productosService.insProductos(request);
        log.info("Response Insertar Productos:" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *Endpoint que muestra los productos (pantallas)
     * @param request
     * @return
     */
    @PostMapping(path = "/datPermisosProd" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatPerProdResponse> datPermisosProd(@RequestBody DatPerProdRequest request){
        log.info("INICIA PROCESO DE OBTENCION DE INFORMACION PERMISOS PRODUCTO");
        log.info(request.toString());
        DatPerProdResponse response = productosService.datPermisosProd(request);
        log.info("Response Permisos Producto:" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));

    }

    /**
     * Endpoint que muestra tipos de permisos por producto(pantallas)
     * @param request
     * @return
     */
    @PostMapping(path = "/daTiposPermisos" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DaTiposPermiResponse> daTiposPermisos (@RequestBody DaTiposPermiRequest request){
        log.info("INICIA PROCESO DE OBTENCION DE INFORMACION TIPOS DE PERMISOS");
        log.info(request.toString());
        DaTiposPermiResponse response = productosService.daTiposPermisos(request);
        log.info("Response Tipos de Permisos:" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Endpoint que inserta los permisos por producto (pantallas)
     * @param request
     * @return
     */
    @PostMapping(path = "/insPermisos" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<InsPermisoResponse>insPermisos(@RequestBody InsPermisoRequest request){
        log.info("INICIA PROCESO DE INSERTAR PERMISOS");
        log.info(request.toString());
        InsPermisoResponse response = productosService.insPermisos(request);
        log.info("Response Insertar Permisos:" + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));

    }




}
