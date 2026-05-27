package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.*;
import com.logis.api.admin.dbresponse.DBAdmin.*;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosRelRol;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosModulo;
import com.logis.api.admin.exception.LogContext;
import com.logis.api.admin.repositories.AdminRepo;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.request.AdminRequest.*;
import com.logis.api.admin.response.AdminResponse.DatosModuloResponse;
import com.logis.api.admin.response.AdminResponse.*;
import com.logis.api.admin.response.AdminResponse.DatosRelRolResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.AdminService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;

import java.sql.SQLException;

import static com.logis.api.admin.utils.DBUtils.*;

@Service
@Log4j2
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminRepo adminRepo;


    /**
     * Insertar los usuarios de acceso
//     * @param request  p_Usuario_App / p_Nombre_Usuario / p_Password / p_Correo / p_Id_Perfil / p_Usuario / p_Modulo
     * @return Response con HTTPResponse
     */
    @Override
    public AdminInsertarResponse insAcceso(InsAccesoRequest request)throws SQLException{
        AdminInsertarResponse response = new AdminInsertarResponse();
        long start = System.currentTimeMillis();
        try {
            DBAdminInsertarResponse insAcceso = adminRepo.insAcceso(request);

            long start1 = System.currentTimeMillis();

            if(insAcceso.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(insAcceso,insAcceso.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(insAcceso,insAcceso.getCodeErrorDB(),true,0));
            }

            response.setMessage(insAcceso.getMessageDB());
            response.setP_Id_Acceso_App(insAcceso.getP_id_acceso_app());
            response.setStatus(insAcceso.getCodeErrorDB() == 200 || insAcceso.getCodeErrorDB() == 201);

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /crearUsuario" , "JAVA", duration);

            levelLog(response ,"/crearUsuario: " + response.getMessage());

        }catch (Exception e){
            servicesError(response ,e,"crear usuario","/crearUsuario",System.currentTimeMillis() - start);
        }
        return response;
    }

    /**
     * Actualizar Datos de Usuario
     * @param request p_Id_Acceso_App / p_Usuario_App / p_Nombre_Usuario / p_Correo /p_Id_Perfil / p_Usuario / p_Modulo
     * @return Response con HTTPResponse
     */
    public ApiResponse modificarDatosAcceso(ActDatosAccesoRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try{
            DBResponse actDatosAccesoAcceso = adminRepo.modificarDatosAcceso(request);

            long start1 = System.currentTimeMillis();

            if(actDatosAccesoAcceso.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(actDatosAccesoAcceso,actDatosAccesoAcceso.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(actDatosAccesoAcceso,actDatosAccesoAcceso.getCodeErrorDB(),true,0));
            }

            response.setMessage(actDatosAccesoAcceso.getMessageDB());
            response.setStatus(actDatosAccesoAcceso.getCodeErrorDB() == 200 || actDatosAccesoAcceso.getCodeErrorDB() == 201);

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /modificarUsuario" , "JAVA", duration);

            levelLog(response ,"/modificarUsuario: " + response.getMessage());
        }catch (Exception e){
            servicesError(response ,e,"modificar usuario","/modificarUsuario",System.currentTimeMillis() - start);
        }
        return response;
    }
    /**
     *Bloquear usuario
     * @param request p_Id_Acceso_App / p_Usuario / p_Modulo
     * @return Response con HTTPResponse
     */
    public ApiResponse bloqueAcceso(BloqueoAccesoRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try{
            DBResponse bloqueAccesoResponse = adminRepo.bloqueAcceso(request);

            long start1 = System.currentTimeMillis();

            if(bloqueAccesoResponse.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(bloqueAccesoResponse,bloqueAccesoResponse.getCodeErrorDB(),true,1));
            }else{
                response.setCodeApi(validatorErrorBD(bloqueAccesoResponse,bloqueAccesoResponse.getCodeErrorDB(),true,1));
            }
            response.setMessage(bloqueAccesoResponse.getMessageDB());
            response.setStatus(bloqueAccesoResponse.getCodeErrorDB() == 200 || bloqueAccesoResponse.getCodeErrorDB() == 201);

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /bloquearUsuario" , "JAVA", duration);

            levelLog(response ,"/bloquearUsuario: " + response.getMessage());

        }catch (Exception e){
            servicesError(response ,e,"bloquear usuario","/bloquearUsuario",System.currentTimeMillis() - start);
        }
        return response;
    }
    /**
     * Datos de usuario
     * @param request p_Id_Acceso_App
     * @return Response con HTTPResponse
     */
    public AdminAccesosResponse dataAcceso(DataAccesoRequest request)throws SQLException{
        AdminAccesosResponse response = new AdminAccesosResponse();
        long start = System.currentTimeMillis();
        try{
            DBAdminAccesosResponse dataAccesosResponse = adminRepo.dataAcceso(request);

            long start1 = System.currentTimeMillis();

            if(dataAccesosResponse.getCodeErrorDB() == 1){
                boolean condition = !dataAccesosResponse.getDataAccesos().isEmpty();
                response.setCodeApi(validatorErrorBD(dataAccesosResponse,dataAccesosResponse.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(dataAccesosResponse,dataAccesosResponse.getCodeErrorDB(),true,1));
            }

            response.setMessage(dataAccesosResponse.getMessageDB());
            response.setStatus(dataAccesosResponse.getCodeErrorDB() == 200 || dataAccesosResponse.getCodeErrorDB() == 201);
            response.setDataAccesos(dataAccesosResponse.getDataAccesos());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /listadoUsuario" , "JAVA", duration);

            levelLog(response ,"/listadoUsuario: " + response.getMessage());

        }catch (Exception e){
            servicesError(response ,e,"listado usuario","/listadoUsuario",System.currentTimeMillis() - start);
        }
        return response;
    }


    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    public DatosPerfilResponse datosPerfil(DatosPerfilRequest request)throws SQLException{
        DatosPerfilResponse response = new DatosPerfilResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosPerfilResponse datosPerfil = adminRepo.datosPerfil(request);

            long start1 = System.currentTimeMillis();

            if(datosPerfil.getCodeErrorDB() == 1){
                boolean condition = !datosPerfil.getDatosPerfil().isEmpty();
                response.setCodeApi(validatorErrorBD(datosPerfil,datosPerfil.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datosPerfil,datosPerfil.getCodeErrorDB(),true,1));
            }

            response.setStatus(datosPerfil.getCodeErrorDB() == 200 || datosPerfil.getCodeErrorDB() == 201);
            response.setMessage(datosPerfil.getMessageDB());
            response.setDatosPerfil(datosPerfil.getDatosPerfil());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosPerfiles" , "JAVA", duration);

            levelLog(response ,"/datosPerfiles: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos perfiles","/datosPerfiles",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosRolesResponse datosRoles(DatosRolesResquest request)throws SQLException{
        DatosRolesResponse response = new DatosRolesResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosRolesResponse datosRoles = adminRepo.datosRoles(request);

            long start1 = System.currentTimeMillis();

            if(datosRoles.getCodeErrorDB() == 1){
                boolean condition = !datosRoles.getDatosRoles().isEmpty();
                response.setCodeApi(validatorErrorBD(datosRoles,datosRoles.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datosRoles,datosRoles.getCodeErrorDB(),true,1));
            }

            response.setStatus(datosRoles.getCodeErrorDB() == 200 || datosRoles.getCodeErrorDB() == 201);
            response.setMessage(datosRoles.getMessageDB());
            response.setDatosRoles(datosRoles.getDatosRoles());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosRoles" , "JAVA", duration);

            levelLog(response ,"/datosRoles: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos roles","/datosRoles",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosUsuarioResponse obtenerDatos(DatosUsuarioRequest request)throws SQLException{
        DatosUsuarioResponse response = new DatosUsuarioResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosUsuarioResponse obtenerDatos = adminRepo.obtenerDatos(request);

            long start1 = System.currentTimeMillis();

            if(obtenerDatos.getCodeErrorDB() == 1){
                boolean condition = !obtenerDatos.getDatosUsuario().isEmpty();
                response.setCodeApi(validatorErrorBD(obtenerDatos,obtenerDatos.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(obtenerDatos,obtenerDatos.getCodeErrorDB(),true,1));
            }
            response.setStatus(obtenerDatos.getCodeErrorDB() == 200 || obtenerDatos.getCodeErrorDB() == 201);
            response.setMessage(obtenerDatos.getMessageDB());
            response.setDatosUsuario(obtenerDatos.getDatosUsuario());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /obtenerDatos" , "JAVA", duration);

            levelLog(response ,"/obtenerDatos: " + response.getMessage());


        } catch (Exception e) {
            servicesError(response ,e,"obtener datos","/obtenerDatos",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosCuentasResponse obtenerCuentas(DatosCuentasRequest request)throws SQLException{
        DatosCuentasResponse response = new DatosCuentasResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosCuentasResponse obtenerCuentas = adminRepo.obtenerCuentas(request);

            long start1 = System.currentTimeMillis();

            if(obtenerCuentas.getCodeErrorDB() == 1){
                boolean condition = !obtenerCuentas.getDatosCuentas().isEmpty();
                response.setCodeApi(validatorErrorBD(obtenerCuentas,obtenerCuentas.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(obtenerCuentas,obtenerCuentas.getCodeErrorDB(),true,1));
            }
            response.setStatus(obtenerCuentas.getCodeErrorDB() == 200 || obtenerCuentas.getCodeErrorDB() == 201);
            response.setMessage(obtenerCuentas.getMessageDB());
            response.setDatosCuentas(obtenerCuentas.getDatosCuentas());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /obtenerCuentas" , "JAVA", duration);

            levelLog(response ,"/obtenerCuentas: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"obtener cuentas","/obtenerCuentas",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosRolesUsuResponse obtenerRoles(DatosRolesUsuRequest request)throws SQLException{
        DatosRolesUsuResponse response = new DatosRolesUsuResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosRolesUsuResponse roles = adminRepo.obtenerRoles(request);

            long start1 = System.currentTimeMillis();

            if(roles.getCodeErrorDB() == 1){
                boolean condition = !roles.getDatosRoles().isEmpty();
                response.setCodeApi(validatorErrorBD(roles,roles.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(roles,roles.getCodeErrorDB(),true,1));
            }

            response.setStatus(roles.getCodeErrorDB() == 200 || roles.getCodeErrorDB() == 201 );
            response.setMessage(roles.getMessageDB());
            response.setDatosRoles(roles.getDatosRoles());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /obtenerRoles" , "JAVA", duration);

            levelLog(response ,"/obtenerRoles: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"obtener roles","/obtenerRoles",System.currentTimeMillis() - start);
        }
        return response;
    }

    public ApiResponse actRoles(ActRolesUsuResquest resquest)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try {
            DBResponse actRoles = adminRepo.actRoles(resquest);

            long start1 = System.currentTimeMillis();

            if(actRoles.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(actRoles,actRoles.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(actRoles,actRoles.getCodeErrorDB(),true,0));
            }
            response.setStatus(actRoles.getCodeErrorDB() == 200 || actRoles.getCodeErrorDB() == 201);
            response.setMessage(actRoles.getMessageDB());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /actRoles" , "JAVA", duration);

            levelLog(response ,"/actRoles: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"actualizar roles","/actRoles",System.currentTimeMillis() - start);
        }
        return response;
    }

    public ApiResponse actCuentas(ActCuentasUsuRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try{
            DBResponse actCuentas = adminRepo.actCuentas(request);

            long start1 = System.currentTimeMillis();

            if(actCuentas.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(actCuentas,actCuentas.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(actCuentas,actCuentas.getCodeErrorDB(),true,0));
            }
            response.setStatus(actCuentas.getCodeErrorDB() == 200 || actCuentas.getCodeErrorDB() == 201 );
            response.setMessage(actCuentas.getMessageDB());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /actCuentas" , "JAVA", duration);

            levelLog(response ,"/actCuentas: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"actualizar cuentas","/actCuentas",System.currentTimeMillis() - start);
        }
        return response;
    }

    public ApiResponse eliminarCuentas(EliCuentasUsuRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try {
            DBResponse eliminarCuentas = adminRepo.eliminarCuentas(request);

            long start1 = System.currentTimeMillis();

            if(eliminarCuentas.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(eliminarCuentas,eliminarCuentas.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(eliminarCuentas,eliminarCuentas.getCodeErrorDB(),true,0));
            }

            response.setStatus(eliminarCuentas.getCodeErrorDB() == 200 || eliminarCuentas.getCodeErrorDB() == 201);
            response.setMessage(eliminarCuentas.getMessageDB());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /eliminarCuentas" , "JAVA", duration);

            levelLog(response ,"/eliminarCuentas: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"eliminar cuentas","/eliminarCuentas",System.currentTimeMillis() - start);
        }
        return response;
    }

    /**
     *Desbloquear usuario
     * @param request p_Id_Acceso_App / p_Usuario / p_Modulo
     * @return Response con HTTPResponse
     */
    public ApiResponse desbloquearUsuario(DesbloquearUsuRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try{
            DBResponse desbloquearAccesoResponse = adminRepo.desbloquearUsuario(request);

            long start1 = System.currentTimeMillis();

            if(desbloquearAccesoResponse.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(desbloquearAccesoResponse,desbloquearAccesoResponse.getCodeErrorDB(),true,1));
            }else{
                response.setCodeApi(validatorErrorBD(desbloquearAccesoResponse,desbloquearAccesoResponse.getCodeErrorDB(),true,1));
            }
            response.setMessage(desbloquearAccesoResponse.getMessageDB());
            response.setStatus(desbloquearAccesoResponse.getCodeErrorDB() == 200 || desbloquearAccesoResponse.getCodeErrorDB() == 201);

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /desbloquearUsuario" , "JAVA", duration);

            levelLog(response ,"/desbloquearUsuario: " + response.getMessage());

        }catch (Exception e){
            servicesError(response ,e,"desbloquear usuario","/desbloquearUsuario",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosOrfeoResponse datosOrfeo(DatosOrfeoRequest request)throws SQLException{
        DatosOrfeoResponse response = new DatosOrfeoResponse();
        long start = System.currentTimeMillis();
        try {
             DBDatosOrfeoResponse datosOrfeo = adminRepo.datosOrfeo(request);

            long start1 = System.currentTimeMillis();

            if(datosOrfeo.getCodeErrorDB() == 1){
                boolean condition = !datosOrfeo.getDatos().isEmpty();
                response.setCodeApi(validatorErrorBD(datosOrfeo,datosOrfeo.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datosOrfeo,datosOrfeo.getCodeErrorDB(),true,1));
            }

            response.setStatus(datosOrfeo.getCodeErrorDB() == 200 || datosOrfeo.getCodeErrorDB() == 201);
            response.setMessage(datosOrfeo.getMessageDB());
            response.setDatos(datosOrfeo.getDatos());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosIdOrfeo" , "JAVA", duration);

            levelLog(response ,"/datosIdOrfeo: " + response.getMessage());



        } catch (Exception e) {
            servicesError(response ,e,"datos id orfeo","/datosIdOrfeo",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosRelAccRolResponse datosRelAccesoRol(DatosRelRolRequest request){
        DatosRelAccRolResponse response = new DatosRelAccRolResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosRelAccRol datosRelAccRol = adminRepo.datosRelAccesoRol(request);

            long start1 = System.currentTimeMillis();
            if(datosRelAccRol.getCodeErrorDB() == 1){
                boolean condition = !datosRelAccRol.getDatosRelAccRol().isEmpty();
                response.setCodeApi(validatorErrorBD(datosRelAccRol,datosRelAccRol.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datosRelAccRol,datosRelAccRol.getCodeErrorDB(),true,1));
            }
            response.setStatus(datosRelAccRol.getCodeErrorDB() == 200 || datosRelAccRol.getCodeErrorDB() == 201);
            response.setMessage(datosRelAccRol.getMessageDB());
            response.setDatosRelAccRol(datosRelAccRol.getDatosRelAccRol());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosRelAccesoRol" , "JAVA", duration);

            levelLog(response ,"/datosRelAccesoRol: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos relacion acceso rol","/datosRelAccesoRol",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosRelRolResponse datoRelRol(DatosRelRolRequest request){
        DatosRelRolResponse response = new DatosRelRolResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosRelRol datos = adminRepo.datosRelRol(request);

            long start1 = System.currentTimeMillis();

            if(datos.getCodeErrorDB() == 1){
                boolean condition = !datos.getDatosRelacionadosRol().isEmpty();
                response.setCodeApi(validatorErrorBD(datos,datos.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datos,datos.getCodeErrorDB(),true,1));
            }

            response.setStatus(datos.getCodeErrorDB() == 200 || datos.getCodeErrorDB() == 201);
            response.setMessage(datos.getMessageDB());
            response.setDatosRelacionadosRol(datos.getDatosRelacionadosRol());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosRelRol" , "JAVA", duration);

            levelLog(response ,"/datosRelRol: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos relacion rol","/datosRelRol",System.currentTimeMillis() - start);
        }
        return response;
    }

    public ApiResponse insertarRelAccesoRol(InsRelAccesoRolRequest request){
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try {
            DBResponse insRelAccesoRol = adminRepo.insertarRelAccesoRol(request);

            long start1 = System.currentTimeMillis();

            if(insRelAccesoRol.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(insRelAccesoRol,insRelAccesoRol.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(insRelAccesoRol,insRelAccesoRol.getCodeErrorDB(),true,0));
            }

            response.setMessage(insRelAccesoRol.getMessageDB());
            response.setStatus(insRelAccesoRol.getCodeErrorDB() == 200 || insRelAccesoRol.getCodeErrorDB() == 201);

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /insertarRelAccesoRol" , "JAVA", duration);

            levelLog(response ,"/insertarRelAccesoRol: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"agregar menu","/insertarRelAccesoRol",System.currentTimeMillis() - start);
        }
        return response;
    }

    @Override
    public DatosModuloResponse datosModulo(DatosModuloRequest request){
        DatosModuloResponse response = new DatosModuloResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosModulo datosModulo = adminRepo.datosModulo(request);

            long start1 = System.currentTimeMillis();

            if(datosModulo.getCodeErrorDB() == 1){
                boolean condition = !datosModulo.getDatosModulo().isEmpty();
                response.setCodeApi(validatorErrorBD(datosModulo,datosModulo.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(datosModulo,datosModulo.getCodeErrorDB(),true,1));
            }

            response.setStatus(datosModulo.getCodeErrorDB() == 200 || datosModulo.getCodeErrorDB() == 201);
            response.setMessage(datosModulo.getMessageDB());
            response.setDatosModulo(datosModulo.getDatosModulo());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosModulo" , "JAVA", duration);

            levelLog(response ,"/datosModulo: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos modulo","/datosModulo",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosCargoResponse datosCargo(DatosCargoRequest request){
        DatosCargoResponse response = new DatosCargoResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosCargo cargos = adminRepo.datosCargo(request);

            long start1 = System.currentTimeMillis();

            if(cargos.getCodeErrorDB() == 1){
                boolean condition = !cargos.getCargos().isEmpty();
                response.setCodeApi(validatorErrorBD(cargos,cargos.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(cargos,cargos.getCodeErrorDB(),true,1));
            }
            response.setStatus(cargos.getCodeErrorDB() == 200 || cargos.getCodeErrorDB() == 201);
            response.setMessage(cargos.getMessageDB());
            response.setCargos(cargos.getCargos());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosCargo" , "JAVA", duration);

            levelLog(response ,"/datosCargo: " + response.getMessage());


        } catch (Exception e) {
            servicesError(response ,e,"datos cargo","/datosCargo",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatosClienteResponse datosCliente(DatosClienteRequest request){
        DatosClienteResponse response = new DatosClienteResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatosCliente cliente = adminRepo.datosCliente(request);

            long start1 = System.currentTimeMillis();

            if(cliente.getCodeErrorDB() == 1){
                boolean condition = !cliente.getDatosCliente().isEmpty();
                response.setCodeApi(validatorErrorBD(cliente,cliente.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(cliente,cliente.getCodeErrorDB(),true,1));
            }

            response.setStatus(cliente.getCodeErrorDB() == 200 || cliente.getCodeErrorDB() == 201);
            response.setMessage(cliente.getMessageDB());
            response.setDatosCliente(cliente.getDatosCliente());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /datosIdCliente" , "JAVA", duration);

            levelLog(response ,"/datosIdCliente: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"datos id cliente","/datosIdCliente",System.currentTimeMillis() - start);
        }
        return response;
    }

    public ApiResponse eliminarRoles(EliminarRolesUsuRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        long start = System.currentTimeMillis();
        try {
            DBResponse eliRoles = adminRepo.eliminarRoles(request);

            long start1 = System.currentTimeMillis();

            if(eliRoles.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(eliRoles,eliRoles.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(eliRoles,eliRoles.getCodeErrorDB(),true,0));
            }
            response.setStatus(eliRoles.getCodeErrorDB() == 200 || eliRoles.getCodeErrorDB() == 201);
            response.setMessage(eliRoles.getMessageDB());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /eliminaRoles" , "JAVA", duration);

            levelLog(response ,"/eliminaRoles: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"eliminar roles","/eliminaRoles",System.currentTimeMillis() - start);
        }
        return response;
    }

    public DatAsignadoResponse datAsigando(DatAsignadoRequest request){
        DatAsignadoResponse response = new DatAsignadoResponse();
        long start = System.currentTimeMillis();
        try {
            DBDatAsignado asignados = adminRepo.datAsignado(request);

            long start1 = System.currentTimeMillis();

            if(asignados.getCodeErrorDB() == 1){
                boolean condition = !asignados.getAsignados().isEmpty();
                response.setCodeApi(validatorErrorBD(asignados,asignados.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(asignados,asignados.getCodeErrorDB(),true,1));
            }

            response.setStatus(asignados.getCodeErrorDB() == 200 || asignados.getCodeErrorDB() == 201);
            response.setMessage(asignados.getMessageDB());
            response.setAsignados(asignados.getAsignados());

            long duration = System.currentTimeMillis() - start1;
            LogContext.addService("SERVICES: /asignado" , "JAVA", duration);

            levelLog(response ,"/asignado: " + response.getMessage());

        } catch (Exception e) {
            servicesError(response ,e,"asignado","/asignado",System.currentTimeMillis() - start);
        }
        return response;
    }
}
