package com.logis.api.admin.controller;

import com.logis.api.admin.exception.LogContext;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.request.AdminRequest.*;
import com.logis.api.admin.request.AdminRequest.DatosRelRolRequest;
import com.logis.api.admin.request.AdminRequest.InsRelAccesoRolRequest;
import com.logis.api.admin.response.AdminResponse.DatosModuloResponse;
import com.logis.api.admin.response.AdminResponse.*;
import com.logis.api.admin.response.AdminResponse.DatosRelAccRolResponse;
import com.logis.api.admin.response.AdminResponse.DatosRelRolResponse;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.services.impl.AdminServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@Log4j2
@RestController
@RequestMapping("/apiadmin")
@Tag(name = "Administrador ", description = "Administra las cuentas de los usuarios")
public class AdminController {

    @Autowired
    private AdminServiceImpl adminService;
    /**
     * Insertar los usuarios de acceso
     * @param request   p_Usuario_App / p_Nombre_Usuario / p_Password / p_Correo / p_Id_Perfil / p_Usuario / p_Modulo
     * @return Procedimiento que Retorna el Id generado en el registro de accesos
     * @throws SQLException
     */
    @PostMapping(path = "/crearUsuario",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AdminInsertarResponse> insAcceso(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody InsAccesoRequest request)throws SQLException{
        LogContext.init(uuid);
        AdminInsertarResponse response = adminService.insAcceso(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }
    /**
     *Actualizar datos de usuario
     * @param request p_Id_Acceso_App / p_Usuario_App / p_Nombre_Usuario / p_Correo /p_Id_Perfil / p_Usuario / p_Modulo
     * @return Procedimiento que retorna un mensaje y su codigo de error
     * @throws SQLException
     */
    @PostMapping(path = "/modificarUsuario",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> actDatosAcceso(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody ActDatosAccesoRequest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.modificarDatosAcceso(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *Bloquear usuario
     * @param request p_Id_Acceso_App / p_Usuario / p_Modulo
     * @return Procedimiento que retorna un mensaje y su codigo de error
     * @throws SQLException
     */
    @PostMapping(path = "/bloquearUsuario",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> bloqueAcceso(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody BloqueoAccesoRequest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.bloqueAcceso(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     * Datos de usuario
     * @param request p_Id_Acceso_App
     * @return Procedimiento que retorna un cursor con los datos del o los usuarios dados de alta
     * @throws SQLException
     */
    @PostMapping(path="/listadoUsuario", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AdminAccesosResponse> dataAccesos(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DataAccesoRequest request)throws SQLException{
        LogContext.init(uuid);
        AdminAccesosResponse response = adminService.dataAcceso(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path = "/datosPerfiles" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosPerfilResponse>datosPerfil(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosPerfilRequest request)throws SQLException{
        LogContext.init(uuid);
        DatosPerfilResponse response = adminService.datosPerfil(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param resquest
     * @return
     * @throws SQLException
     */

    @PostMapping(path = "/datosRoles",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosRolesResponse>datosRoles(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosRolesResquest resquest)throws SQLException{
        LogContext.init(uuid);
        DatosRolesResponse response = adminService.datosRoles(resquest);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));

    }

    /***
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path="/obtenerDatos",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosUsuarioResponse>obtenerDatos(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosUsuarioRequest request)throws SQLException{
        LogContext.init(uuid);
        DatosUsuarioResponse response = adminService.obtenerDatos(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path = "/obtenerCuentas",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosCuentasResponse>obtenerCuentas(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosCuentasRequest request)throws SQLException{
        LogContext.init(uuid);
        DatosCuentasResponse response = adminService.obtenerCuentas(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path = "/obtenerRoles",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosRolesUsuResponse>obtenerRoles(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosRolesUsuRequest request)throws SQLException{
        LogContext.init(uuid);
        DatosRolesUsuResponse response = adminService.obtenerRoles(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path = "/actRoles",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>actRoles(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody ActRolesUsuResquest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.actRoles(request);
        return  new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));

    }

    /**
     * .
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path = "/actCuentas" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>actCuentas(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody ActCuentasUsuRequest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.actCuentas(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path="/eliminarCuentas",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>eliminarCuentas(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody EliCuentasUsuRequest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.eliminarCuentas(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(path = "/desbloquearUsuario" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>desbloquearUsuario(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DesbloquearUsuRequest request)throws SQLException{
        ApiResponse response = adminService.desbloquearUsuario(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * @param request
     * @return
     * @throws SQLException
     */
    @PostMapping(value = "/datosIdOrfeo",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosOrfeoResponse>datosOrfeo(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosOrfeoRequest request )throws SQLException{
        LogContext.init(uuid);
        DatosOrfeoResponse response = adminService.datosOrfeo(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     *Endpoint que regresara los usuarios(accesos) creados o usuarios(accesos) asociados a un rol.
     * @param request
     * @return
     */
    @PostMapping(value = "/datosRelAccesoRol" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosRelAccRolResponse> datosRelAccesoRol (@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosRelRolRequest request){
        LogContext.init(uuid);
        DatosRelAccRolResponse response = adminService.datosRelAccesoRol(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     *Endpoint que regresara los roles creados o roles asociados a un usuario (acceso).
     * @param request
     * @return
     */
    @PostMapping(value = "/datosRelRol" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosRelRolResponse> datosRelRol (@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosRelRolRequest request){
        LogContext.init(uuid);
        DatosRelRolResponse response = adminService.datoRelRol(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    /**
     *
     * Endpoint inserta la relación del acceso con el rol.
     * @param request
     * @return
     */
    @PostMapping(path = "/insertarRelAccesoRol" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>insertarRelAccesoRol(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody InsRelAccesoRolRequest request){
        LogContext.init(uuid);
        ApiResponse response = adminService.insertarRelAccesoRol(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }


    /**
     * Endpoint que regresa el conjunto de datos de los modulos
     * @param request
     * @return
     */
    @PostMapping(path = "/datosModulo" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosModuloResponse> datosModulo (@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosModuloRequest request){
        LogContext.init(uuid);
        DatosModuloResponse response = adminService.datosModulo(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path = "/datosCargo", produces = MediaType.APPLICATION_JSON_VALUE)
    public  ResponseEntity<DatosCargoResponse> datosCargo (@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosCargoRequest request){
        LogContext.init(uuid);
        DatosCargoResponse response = adminService.datosCargo(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path = "/datosIdCliente", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatosClienteResponse> datosCliente (@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatosClienteRequest request){
        LogContext.init(uuid);
        DatosClienteResponse response = adminService.datosCliente(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path = "/eliminaRoles" ,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>eliminarRoles(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody EliminarRolesUsuRequest request)throws SQLException{
        LogContext.init(uuid);
        ApiResponse response = adminService.eliminarRoles(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path = "/asignado", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DatAsignadoResponse> datAsignado(@RequestHeader (value = "x-uuid", required = false) String uuid,@RequestBody DatAsignadoRequest request){
        LogContext.init(uuid);
        DatAsignadoResponse response = adminService.datAsigando(request);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }


}
