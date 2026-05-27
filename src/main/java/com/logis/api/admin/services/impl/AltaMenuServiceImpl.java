package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.DBAltaMenu.DBDatosDetMenu;
import com.logis.api.admin.dbresponse.DBAltaMenu.DBDatosMenu;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.repositories.AltaMenuRepo;
import com.logis.api.admin.request.AltaMenuRequest.*;
import com.logis.api.admin.response.AltaMenuResponse.DatosDetMenuResponse;
import com.logis.api.admin.response.AltaMenuResponse.DatosMenuResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.AltaMenuService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class AltaMenuServiceImpl implements AltaMenuService {
    @Autowired
    private AltaMenuRepo altaMenuRepo;

    @Override
    public DatosMenuResponse datosMenu(DatosMenuRequest request){
        DatosMenuResponse response = new DatosMenuResponse();
        try {
            DBDatosMenu datosMenu = altaMenuRepo.datosMenu(request);
            if(datosMenu.getCodeErrorDB() == 1){
                if(datosMenu.getDatosMenu().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosMenu.getMessageDB());
                    response.setDatosMenu(datosMenu.getDatosMenu());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosMenu.getMessageDB());
                    response.setDatosMenu(datosMenu.getDatosMenu());
                }
            }else if (datosMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosMenu.getMessageDB());
                response.setDatosMenu(datosMenu.getDatosMenu());
            } else if (datosMenu.getCodeErrorDB() == 2 || datosMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosMenu.getMessageDB());
                response.setDatosMenu(datosMenu.getDatosMenu());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public DatosDetMenuResponse datosDetMenu(DatosMenuRequest request){
        DatosDetMenuResponse response = new DatosDetMenuResponse();
        try {
            DBDatosDetMenu datosDetMenu = altaMenuRepo.datosDetMenu(request);
            if(datosDetMenu.getCodeErrorDB() == 1){
                if(datosDetMenu.getDetMenu().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosDetMenu.getMessageDB());
                    response.setDetMenu(datosDetMenu.getDetMenu());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosDetMenu.getMessageDB());
                    response.setDetMenu(datosDetMenu.getDetMenu());
                }
            }else if (datosDetMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosDetMenu.getMessageDB());
                response.setDetMenu(datosDetMenu.getDetMenu());
            } else if (datosDetMenu.getCodeErrorDB() == 2 || datosDetMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosDetMenu.getMessageDB());
                response.setDetMenu(datosDetMenu.getDetMenu());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse insertarMenu(InsertarMenuRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse insertarMenu = altaMenuRepo.insertarMenu(request);
            if(insertarMenu.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(insertarMenu.getMessageDB());

            }else if (insertarMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(insertarMenu.getMessageDB());
            } else if (insertarMenu.getCodeErrorDB() == 2 || insertarMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(insertarMenu.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse insMenu(InsMenuRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse insMenu = altaMenuRepo.insMenu(request);
            if(insMenu.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(insMenu.getMessageDB());

            }else if (insMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(insMenu.getMessageDB());
            } else if (insMenu.getCodeErrorDB() == 2 || insMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(insMenu.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse actMenu(ActMenuRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse actMenu = altaMenuRepo.actMenu(request);
            if(actMenu.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(actMenu.getMessageDB());

            }else if (actMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(actMenu.getMessageDB());
            } else if (actMenu.getCodeErrorDB() == 2 || actMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(actMenu.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse insDetMenu(InsDetMenuRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse insDetMenu = altaMenuRepo.insDetMenu(request);
            if(insDetMenu.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(insDetMenu.getMessageDB());

            }else if (insDetMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(insDetMenu.getMessageDB());
            } else if (insDetMenu.getCodeErrorDB() == 2 || insDetMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(insDetMenu.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

}
