package com.logis.api.admin.services;

import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.request.AdminRequest.*;
import com.logis.api.admin.response.AdminResponse.DatosModuloResponse;
import com.logis.api.admin.response.AdminResponse.*;
import com.logis.api.admin.response.AdminResponse.DatosRelRolResponse;
import com.logis.api.admin.response.ApiResponse;

import java.sql.SQLException;

public interface AdminService {
   /* UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;*/

    AdminInsertarResponse insAcceso(InsAccesoRequest request)throws SQLException;

    ApiResponse modificarDatosAcceso(ActDatosAccesoRequest request) throws SQLException;

    ApiResponse bloqueAcceso(BloqueoAccesoRequest request) throws SQLException;

    AdminAccesosResponse dataAcceso(DataAccesoRequest request)throws  SQLException;

    DatosPerfilResponse datosPerfil(DatosPerfilRequest request)throws SQLException;

    DatosRolesResponse datosRoles(DatosRolesResquest resquest)throws SQLException;

    DatosUsuarioResponse obtenerDatos(DatosUsuarioRequest request)throws SQLException;

    DatosCuentasResponse obtenerCuentas(DatosCuentasRequest request)throws SQLException;

    DatosRolesUsuResponse obtenerRoles(DatosRolesUsuRequest request)throws SQLException;

    ApiResponse actRoles(ActRolesUsuResquest resquest)throws SQLException;

    ApiResponse actCuentas(ActCuentasUsuRequest request)throws SQLException;

    ApiResponse eliminarCuentas(EliCuentasUsuRequest request)throws SQLException;

    ApiResponse desbloquearUsuario(DesbloquearUsuRequest request)throws SQLException;

    DatosOrfeoResponse datosOrfeo(DatosOrfeoRequest request)throws SQLException;

    DatosRelAccRolResponse datosRelAccesoRol(DatosRelRolRequest request);

    DatosRelRolResponse datoRelRol(DatosRelRolRequest request);

    ApiResponse insertarRelAccesoRol(InsRelAccesoRolRequest request);

    DatosModuloResponse datosModulo(DatosModuloRequest request);

    DatosCargoResponse datosCargo(DatosCargoRequest request);

    DatosClienteResponse datosCliente(DatosClienteRequest request);

    ApiResponse eliminarRoles(EliminarRolesUsuRequest request)throws SQLException;

    DatAsignadoResponse datAsigando(DatAsignadoRequest request);
}
