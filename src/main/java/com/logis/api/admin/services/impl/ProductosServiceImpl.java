package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.DBProductos.*;
import com.logis.api.admin.repositories.ProductoRepo;
import com.logis.api.admin.request.ProductosRequest.*;
import com.logis.api.admin.response.ProductosResponse.*;
import com.logis.api.admin.services.ProductosService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class ProductosServiceImpl implements ProductosService {

    @Autowired
    private ProductoRepo altaProducto;

    @Override
    public DatosProductoResponse datosProductos(DatosProductoRequest request){
        DatosProductoResponse response = new DatosProductoResponse();
        try {
            DBDatosProductos datosProductos = altaProducto.datosProductos(request);
            if(datosProductos.getCodeErrorDB() == 1){
                if(datosProductos.getProductos().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosProductos.getMessageDB());
                    response.setProductos(datosProductos.getProductos());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosProductos.getMessageDB());
                    response.setProductos(datosProductos.getProductos());
                }
            }else if (datosProductos.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosProductos.getMessageDB());
                response.setProductos(datosProductos.getProductos());
            } else if (datosProductos.getCodeErrorDB() == 2 || datosProductos.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosProductos.getMessageDB());
                response.setProductos(datosProductos.getProductos());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public InsProductoResponse insProductos(InsProductoRequest request){
        InsProductoResponse response = new InsProductoResponse();
        try {
             DBInsProducto insProducto = altaProducto.insProductos(request);
            if(insProducto.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(insProducto.getMessageDB());
                response.setP_id_producto_generado(insProducto.getP_id_producto_generado());

            }else if (insProducto.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(insProducto.getMessageDB());
                response.setP_id_producto_generado(insProducto.getP_id_producto_generado());
            } else if (insProducto.getCodeErrorDB() == 2 || insProducto.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(insProducto.getMessageDB());
                response.setP_id_producto_generado(insProducto.getP_id_producto_generado());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;

    }

    public DatPerProdResponse datPermisosProd(DatPerProdRequest request){
        DatPerProdResponse response = new DatPerProdResponse();
        try {
            DBDatPermisosProducto permisosProducto = altaProducto.datPermisosProd(request);
            if(permisosProducto.getCodeErrorDB() == 1){
                if(permisosProducto.getPermisos_productos().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(permisosProducto.getMessageDB());
                    response.setPermisos_productos(permisosProducto.getPermisos_productos());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(permisosProducto.getMessageDB());
                    response.setPermisos_productos(permisosProducto.getPermisos_productos());
                }
            }else if (permisosProducto.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(permisosProducto.getMessageDB());
                response.setPermisos_productos(permisosProducto.getPermisos_productos());
            } else if (permisosProducto.getCodeErrorDB() == 2 || permisosProducto.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(permisosProducto.getMessageDB());
                response.setPermisos_productos(permisosProducto.getPermisos_productos());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }


    public DaTiposPermiResponse daTiposPermisos(DaTiposPermiRequest request){
        DaTiposPermiResponse response = new DaTiposPermiResponse();
        try {
            DBDaTiposPermisos tiposPermisos = altaProducto.daTiposPermisos(request);
            if(tiposPermisos.getCodeErrorDB() == 1){
                if(tiposPermisos.getTipos_Permisos().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(tiposPermisos.getMessageDB());
                    response.setTipos_Permisos(tiposPermisos.getTipos_Permisos());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(tiposPermisos.getMessageDB());
                    response.setTipos_Permisos(tiposPermisos.getTipos_Permisos());
                }
            }else if (tiposPermisos.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(tiposPermisos.getMessageDB());
                response.setTipos_Permisos(tiposPermisos.getTipos_Permisos());
            } else if (tiposPermisos.getCodeErrorDB() == 2 || tiposPermisos.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(tiposPermisos.getMessageDB());
                response.setTipos_Permisos(tiposPermisos.getTipos_Permisos());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public InsPermisoResponse insPermisos(InsPermisoRequest request){
        InsPermisoResponse response = new InsPermisoResponse();
        try{
        DBInsPermisos insPermisos = altaProducto.insPermisos(request);
        if(insPermisos.getCodeErrorDB() == 1 ){
            response.setCodeApi(201);
            response.setStatus(true);
            response.setMessage(insPermisos.getMessageDB());
            response.setP_id_producto_generado(insPermisos.getP_id_producto_generado());

        }else if (insPermisos.getCodeErrorDB() == 0){
            response.setCodeApi(400);
            response.setStatus(false);
            response.setMessage(insPermisos.getMessageDB());
            response.setP_id_producto_generado(insPermisos.getP_id_producto_generado());
        } else if (insPermisos.getCodeErrorDB() == 2 || insPermisos.getCodeErrorDB() == 3) {
            response.setCodeApi(205);
            response.setStatus(false);
            response.setMessage(insPermisos.getMessageDB());
            response.setP_id_producto_generado(insPermisos.getP_id_producto_generado());
        }
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
        return response;
    }


}
