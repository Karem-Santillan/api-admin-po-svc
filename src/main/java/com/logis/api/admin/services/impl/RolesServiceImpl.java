package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.dbresponse.DBRoles.*;
import com.logis.api.admin.repositories.RolesRepo;
import com.logis.api.admin.request.RolesRequest.*;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.RolesResponse.*;
import com.logis.api.admin.services.RolesService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class RolesServiceImpl implements RolesService {

    @Autowired
    private RolesRepo rolesRepo;

    public DatosRolesGralResponse datosRolesGral(DatosRolesGralRequest request){
        DatosRolesGralResponse response = new DatosRolesGralResponse();
        try {
            DBDatosRolesGral datosRoles = rolesRepo.datosRolesGral(request);
            if(datosRoles.getCodeErrorDB() == 1){
                if(datosRoles.getRolesGral().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosRoles.getMessageDB());
                    response.setRolesGral(datosRoles.getRolesGral());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosRoles.getMessageDB());
                    response.setRolesGral(datosRoles.getRolesGral());
                }
            }else if (datosRoles.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosRoles.getMessageDB());
                response.setRolesGral(datosRoles.getRolesGral());
            } else if (datosRoles.getCodeErrorDB() == 2 || datosRoles.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosRoles.getMessageDB());
                response.setRolesGral(datosRoles.getRolesGral());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public DatTiposRolesResponse datTiposRoles(DatTiposRolesRequest request){
        DatTiposRolesResponse response = new DatTiposRolesResponse();
        try {
            DBDatTiposRoles datosTposRoles = rolesRepo.datTiposRoles(request);
            if(datosTposRoles.getCodeErrorDB() == 1){
                if(datosTposRoles.getTiposRoles().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosTposRoles.getMessageDB());
                    response.setTiposRoles(datosTposRoles.getTiposRoles());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosTposRoles.getMessageDB());
                    response.setTiposRoles(datosTposRoles.getTiposRoles());
                }
            }else if (datosTposRoles.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosTposRoles.getMessageDB());
                response.setTiposRoles(datosTposRoles.getTiposRoles());
            } else if (datosTposRoles.getCodeErrorDB() == 2 || datosTposRoles.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosTposRoles.getMessageDB());
                response.setTiposRoles(datosTposRoles.getTiposRoles());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public InsertaRolesResponse insertaRoles(InsertaRolesRequest request){
        InsertaRolesResponse response = new InsertaRolesResponse();
        try{
            DBInsertaRoles insertaRolesles = rolesRepo.insertaRoles(request);
            if(insertaRolesles.getCodeErrorDB() == 1 ){
                response.setCodeApi(201);
                response.setStatus(true);
                response.setMessage(insertaRolesles.getMessageDB());
                response.setP_id_rol_generado(insertaRolesles.getP_id_rol_generado());

            }else if (insertaRolesles.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(insertaRolesles.getMessageDB());
                response.setP_id_rol_generado(insertaRolesles.getP_id_rol_generado());
            } else if (insertaRolesles.getCodeErrorDB() == 2 || insertaRolesles.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(insertaRolesles.getMessageDB());
                response.setP_id_rol_generado(insertaRolesles.getP_id_rol_generado());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public InsRolesJerarResponse insRolesJerarquia(InsRolesJerarRequest request){
        InsRolesJerarResponse response = new InsRolesJerarResponse();
        try {
            DBInsRolesJerarquia insRolesJerarquia =  rolesRepo.insRolesJerarquia(request);
            if(insRolesJerarquia.getCodeErrorDB() == 1){
                response.setStatus(true);
                response.setCodeApi(201);
                response.setMessage(insRolesJerarquia.getMessageDB());
                response.setP_id_rol_jer_generado(insRolesJerarquia.getP_id_rol_jer_generado());
            }else if(insRolesJerarquia.getCodeErrorDB() == 0){
                response.setStatus(false);
                response.setCodeApi(400);
                response.setMessage(insRolesJerarquia.getMessageDB());
                response.setP_id_rol_jer_generado(insRolesJerarquia.getP_id_rol_jer_generado());
            } else if (insRolesJerarquia.getCodeErrorDB() == 2 || insRolesJerarquia.getCodeErrorDB() == 3) {
                response.setStatus(false);
                response.setCodeApi(205);
                response.setMessage(insRolesJerarquia.getMessageDB());
                response.setP_id_rol_jer_generado(insRolesJerarquia.getP_id_rol_jer_generado());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }



    public DatRelRolMenuResponse datRelRolMenu(DatRelRolMenuRequest request){
        DatRelRolMenuResponse response = new DatRelRolMenuResponse();
        try {
            DBDatRelRolMenu datosRelRolMenu = rolesRepo.datRelRolMenu(request);
            if(datosRelRolMenu.getCodeErrorDB() == 1){
                if(datosRelRolMenu.getDatosRelMenu().isEmpty()){
                    response.setCodeApi(204);
                    response.setStatus(true);
                    response.setMessage(datosRelRolMenu.getMessageDB());
                    response.setDatosRelMenu(datosRelRolMenu.getDatosRelMenu());
                }else {
                    response.setCodeApi(200);
                    response.setStatus(true);
                    response.setMessage(datosRelRolMenu.getMessageDB());
                    response.setDatosRelMenu(datosRelRolMenu.getDatosRelMenu());
                }
            }else if (datosRelRolMenu.getCodeErrorDB() == 0){
                response.setCodeApi(400);
                response.setStatus(false);
                response.setMessage(datosRelRolMenu.getMessageDB());
                response.setDatosRelMenu(datosRelRolMenu.getDatosRelMenu());
            } else if (datosRelRolMenu.getCodeErrorDB() == 2 || datosRelRolMenu.getCodeErrorDB() == 3) {
                response.setCodeApi(205);
                response.setStatus(false);
                response.setMessage(datosRelRolMenu.getMessageDB());
                response.setDatosRelMenu(datosRelRolMenu.getDatosRelMenu());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }


    public ApiResponse insRelRolMenu(InsRelRolMenuRequest request){
        ApiResponse response = new ApiResponse();
        try {
            DBResponse insRelRolMenU =  rolesRepo.insRelRolMenu(request);
            if(insRelRolMenU.getCodeErrorDB() == 1){
                response.setStatus(true);
                response.setCodeApi(201);
                response.setMessage(insRelRolMenU.getMessageDB());
            }else if(insRelRolMenU.getCodeErrorDB() == 0){
                response.setStatus(false);
                response.setCodeApi(400);
                response.setMessage(insRelRolMenU.getMessageDB());
            } else if (insRelRolMenU.getCodeErrorDB() == 2 || insRelRolMenU.getCodeErrorDB() == 3) {
                response.setStatus(false);
                response.setCodeApi(205);
                response.setMessage(insRelRolMenU.getMessageDB());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }


}
