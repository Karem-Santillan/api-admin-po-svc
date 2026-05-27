package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.*;
import com.logis.api.admin.dbresponse.DBAdmin.*;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosRelRol;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosModulo;
import com.logis.api.admin.exception.LogContext;
import com.logis.api.admin.model.Admin.*;
import com.logis.api.admin.model.Admin.DatosRelAccRolModel;
import com.logis.api.admin.model.Admin.DatosRelRolModel;
import com.logis.api.admin.model.Admin.DatosModuloModel;
import com.logis.api.admin.model.AltaRelAccesoRol.RelAccesoRolRequestModel;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
import com.logis.api.admin.request.AdminRequest.*;
import lombok.extern.log4j.Log4j2;
import oracle.jdbc.pool.OracleDataSource;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.logis.api.admin.utils.DBUtils.ERROR_BD;
import static com.logis.api.admin.utils.DBUtils.handleSQLException;

@Repository
@Log4j2
public class AdminRepo {
    private ResultSet resultSet;

    public final JdbcTemplate jdbcTemplate;

    public AdminRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Value("${jdbc.url}")
    private String url;
    @Value("${jdbc.username}")
    private String user;
    @Value("${jdbc.password}")
    private String pass;


    @Value("${api.db.setquery.timeout.lv1}")
    private Integer setQuerytimeOutL1;

   /*
    @Value("${api.db.setquery.timeout.lv2}")
    private String setqueryTimeOutL2;
    @Value("${api.db.setquery.timeout.lv3}")
    private String setqueryTimeOutL3;
    */

    /**
     * Insertar nuevo usuario
     * @param request p_Usuario_App / p_Nombre_Usuario / p_Password / p_Correo / p_Id_Perfil / p_Usuario / p_Modulo
     * @return Procedimiento que Retorna el Id generado en el registro de accesos
     * @throws SQLException
     */
    public DBAdminInsertarResponse insAcceso(InsAccesoRequest request)throws SQLException{
        DBAdminInsertarResponse response = new DBAdminInsertarResponse();

        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

         long start = 0;
         start = System.currentTimeMillis();
         try ( Connection connection = con.getConnection();
               CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_ACCESO(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");){

             Struct[] structArray = parseRoles(request.getP_Arr_Roles(),connection);
             ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
             ARRAY roles = new ARRAY(desc,connection ,structArray);

             start = System.currentTimeMillis();
             callStatement.setString(1,request.getP_Usuario_App());
             callStatement.setString(2,request.getP_Nombre_Usuario());
             callStatement.setString(3,request.getP_Correo());
             callStatement.setObject(4,request.getP_Id_Perfil());
             callStatement.setObject(5,roles);
             callStatement.setObject(6,request.getP_Id_Cliente());
             callStatement.setObject(7,request.getP_Id_Remitente());
             callStatement.setObject(8,request.getP_Id_Orfeo());
             callStatement.setString(9,request.getP_Usuario());
             callStatement.setString(10,request.getP_Modulo());
             callStatement.setObject(11,request.getP_Id_Acceso_Padre());
             callStatement.registerOutParameter(12, Types.INTEGER);
             callStatement.registerOutParameter(13,Types.VARCHAR);
             callStatement.registerOutParameter(14,Types.INTEGER);
             callStatement.setQueryTimeout(setQuerytimeOutL1);
             callStatement.execute();

             response.setMessageDB(callStatement.getString(13));
             response.setCodeErrorDB(callStatement.getInt(14));
             if(response.getCodeErrorDB() == 1){
                 response.setP_id_acceso_app(callStatement.getInt(12));
             }
             long duration = System.currentTimeMillis() - start;
             LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_INS_ACCESO" , "ORACLE", duration);
         }catch (SQLException e){
             long duration2 = System.currentTimeMillis() - start;
             LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_INS_ACCESO" , "ORACLE", duration2);
             handleSQLException(response ,e , "/crearUsuario");
         }
        return  response;
    }


    private Struct[] parseRoles(List<RolesRequestModel> p_Arr_Roles , Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Roles.size()];

        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);

            for (int index = 0; index < p_Arr_Roles.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Roles.get(index).getRol(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] parseRoles" , "JAVA", duration);
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] parseRoles" , "JAVA", duration2);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }



    /**
     *Actualizar datos de usuario
     * @param request p_Id_Acceso_App / p_Usuario_App / p_Nombre_Usuario / p_Correo /p_Id_Perfil / p_Usuario / p_Modulo
     * @return Procedimiento que retorna un mensaje y su codigo de error
     * @throws SQLException
     */
    public DBResponse modificarDatosAcceso(ActDatosAccesoRequest request)throws SQLException{
        DBResponse response = new DBResponse();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_DATOS_ACCESO(?,?,?,?,?,?,?,?,?,?,?,?)}"); ) {

            callStatement.setObject(1,request.getP_Id_Acceso_ADM());
            callStatement.setObject(2,request.getP_Id_Acceso_App());
            callStatement.setString(3, request.getP_Usuario_App());
            callStatement.setString(4, request.getP_Nombre_Usuario());
            callStatement.setString(5, request.getP_Correo());
            callStatement.setObject(6, request.getP_Id_Orfeo());
            callStatement.setObject(7,request.getP_Id_Acceso_Padre());
            callStatement.setObject(8,request.getP_id_remitente());
            callStatement.setString(9, request.getP_Usuario());
            callStatement.setString(10, request.getP_Modulo());
            callStatement.registerOutParameter(11,Types.VARCHAR);
            callStatement.registerOutParameter(12,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();
            response.setCodeErrorDB(callStatement.getInt(12));
            response.setMessageDB(callStatement.getString(11));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_DATOS_ACCESO" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_DATOS_ACCESO" , "ORACLE", duration2);
            handleSQLException(response,e,"/modificarUsuario");
        }
        return response;
    }


    /**
     *Bloquear usuario
     * @param request p_Id_Acceso_App / p_Usuario / p_Modulo
     * @return Procedimiento que retorna un mensaje y su codigo de error
     * @throws SQLException
     */
    public DBResponse bloqueAcceso(BloqueoAccesoRequest request)throws SQLException{
        DBResponse response = new DBResponse();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(500);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
             CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_BLOQUEO_ACCESO(?,?,?,?,?)}");){

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setString(2, request.getP_Usuario());
            callStatement.setObject(3, request.getP_Modulo());
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();
            response.setMessageDB(callStatement.getString(4));
            response.setCodeErrorDB(callStatement.getInt(5));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_BLOQUEO_ACCESO" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_BLOQUEO_ACCESO" , "ORACLE", duration2);
            handleSQLException(response,e ,"/bloquearUsuario");
        }
        return response;
    }
    /**
     * Datos de usuario
     * @param request p_Id_Acceso_App
     * @return Procedimiento que retorna un cursor con los datos del o los usuarios dados de alta
     * @throws SQLException
     */
    public DBAdminAccesosResponse dataAcceso(DataAccesoRequest request)throws SQLException{
        DBAdminAccesosResponse response = new DBAdminAccesosResponse();
        List<AdminModel> list = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try(Connection connection = dataSource.getConnection();
            CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESOS_JERARQUIA(?,?,?,?)}");){

            callStatement.setObject(1,request.getP_ID_ACCESO_APP());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();
            response.setMessageDB(callStatement.getString(3));
            response.setCodeErrorDB(callStatement.getInt(4));


            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(2);
                if (resultSet != null){
                    while (resultSet.next()){
                        AdminModel accesos = new AdminModel(
                                resultSet.getInt("Id Acceso"),
                                resultSet.getString("Usuario"),
                                resultSet.getString("Nombre Usuario"),
                                resultSet.getString("Vigencia"),
                                resultSet.getString("Correo Eléctronico"),
                                resultSet.getString("Perfil"),
                                resultSet.getString("Estatus"),
                                resultSet.getString("ID_ORFEO"),
                                resultSet.getInt("ROL_CLIENTES"));
                        list.add(accesos);
                    }
                    resultSet.close();
                    response.setDataAccesos(list);
                    if(list.isEmpty()){
                        response.setDataAccesos(list);
                        response.setMessageDB("Tabla sin informacion");
                        return response;
                    }
                }
                response.setMessageDB(callStatement.getString(3));
            }else {
                response.setMessageDB(callStatement.getString(3));
                response.setDataAccesos(list);
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESOS_JERARQUIA" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESOS_JERARQUIA" , "ORACLE", duration2);
            handleSQLException(response,e,"/listadoUsuario");
        }
        return response;
    }

    public DBDatosPerfilResponse datosPerfil(DatosPerfilRequest request)throws SQLException{
        DBDatosPerfilResponse response = new DBDatosPerfilResponse();
        List<DatosPerfilModel> datosPerfil = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_PERFILES(?,?,?,?)");) {

            callStatement.setObject(1,request.getP_Id_Acceso_APP());
            callStatement.registerOutParameter(2 ,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));


            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosPerfilModel listado = new DatosPerfilModel(
                                resultSet.getInt("ID_PERFIL"),
                                resultSet.getString("PERFIL"),
                                resultSet.getInt("ACTIVO")
                        );
                        datosPerfil.add(listado);
                    }
                    resultSet.close();
                    response.setDatosPerfil(datosPerfil);
                    response.setMessageDB(callStatement.getString(3));

                    if(datosPerfil.isEmpty()){
                        response.setDatosPerfil(datosPerfil);
                        response.setMessageDB(response.getMessageDB());
                        return response;
                    }
                }
                response.setMessageDB(callStatement.getString(3));
            }else{
                response.setMessageDB(callStatement.getString(3));
                response.setDatosPerfil(datosPerfil);
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_PERFILES" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_PERFILES" , "ORACLE", duration2);
            handleSQLException(response,e,"/datosPerfiles");
        }
        return response;
    }

    public DBDatosRolesResponse datosRoles(DatosRolesResquest request)throws SQLException{
        DBDatosRolesResponse response = new DBDatosRolesResponse();
        List<DatosRolesModel> datosRoles = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_PORTAL(?,?,?,?,?)");){

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,request.getP_Id_Perfil());
            callStatement.registerOutParameter(3,Types.REF_CURSOR);
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(5));
            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(3);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosRolesModel listado = new DatosRolesModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL"),
                                resultSet.getString("DESCRIPCION")
                        );
                        datosRoles.add(listado);
                    }
                    resultSet.close();
                    response.setDatosRoles(datosRoles);
                    response.setMessageDB(callStatement.getString(4));

                    if(datosRoles.isEmpty()){
                        response.setDatosRoles(datosRoles);
                        response.setMessageDB(response.getMessageDB());
                        return response;
                    }
                }
                response.setMessageDB(response.getMessageDB());
            }else{
                response.setMessageDB(callStatement.getString(4));
                response.setDatosRoles(datosRoles);
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_PORTAL" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_PORTAL" , "ORACLE", duration2);
            handleSQLException(response,e,"/datosRoles");
        }
        return response;
    }

    public DBDatosUsuarioResponse obtenerDatos(DatosUsuarioRequest request)throws SQLException{
        DBDatosUsuarioResponse response = new DBDatosUsuarioResponse();
        List<DatosUsuarioModel> datosUsuario = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
             CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_OBTEN_DATOS_ACCESO(?,?,?,?,?)}");){

            callStatement.setObject(1 ,request.getP_Id_Acceso_ADM());
            callStatement.setObject(2,request.getP_Id_Acceso_App());
            callStatement.registerOutParameter(3,Types.REF_CURSOR);
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(5));
            response.setMessageDB(callStatement.getString(4));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(3);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosUsuarioModel listado = new DatosUsuarioModel(
                                resultSet.getString("USUARIO_APP"),
                                resultSet.getString("NOMBRE_USUARIO"),
                                resultSet.getString("CORREO"),
                                resultSet.getInt("ID_PERFIL"),
                                resultSet.getInt("ID_ORFEO"),
                                resultSet.getInt("ID_ACCESO_ASIGNADO"),
                                resultSet.getInt("REMITENTE")
                        );
                        datosUsuario.add(listado);
                    }
                    resultSet.close();
                    response.setDatosUsuario(datosUsuario);
                    response.setMessageDB(callStatement.getString(4));
                }
            }else{
                response.setMessageDB(callStatement.getString(4));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_OBTEN_DATOS_ACCESO" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_OBTEN_DATOS_ACCESO" , "ORACLE", duration2);
            handleSQLException(response,e,"/obtenerDatos");
        }
        return response;
    }

    public DBDatosCuentasResponse obtenerCuentas(DatosCuentasRequest request)throws SQLException{
        DBDatosCuentasResponse response = new DBDatosCuentasResponse();
        List<DatosCuentasModel> datosCuentas = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return  response;
        }
        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_CORE_ACCESOS.P_DAT_CUENTAS_CLIENTE(?,?,?,?)}");){

            callStatement.setObject(1,request.getIdAccesoApp());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));
            response.setMessageDB(callStatement.getString(3));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosCuentasModel listado = new DatosCuentasModel(
                                resultSet.getInt("Num Cliente"),
                                resultSet.getString("Nombre")
                        );

                        datosCuentas.add(listado);
                    }
                    resultSet.close();
                    response.setMessageDB(callStatement.getString(3));
                    response.setDatosCuentas(datosCuentas);
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
                response.setDatosCuentas(datosCuentas);
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_CORE_ACCESOS.P_DAT_CUENTAS_CLIENTE" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_CORE_ACCESOS.P_DAT_CUENTAS_CLIENTE" , "ORACLE", duration2);
            handleSQLException(response,e,"/obtenerCuentas");
        }
        return response;
    }

    public DBDatosRolesUsuResponse obtenerRoles(DatosRolesUsuRequest request)throws SQLException{
        DBDatosRolesUsuResponse response = new DBDatosRolesUsuResponse();
        List<DatosRolesUsuModel> datosRoles = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_ACCESO(?,?,?,?)}");){

            callStatement.setObject(1,request.getIdAccesoApp());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));
            if(response.getCodeErrorDB() == 1 ){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosRolesUsuModel listadoRol = new DatosRolesUsuModel(
                                resultSet.getInt("ID_ROL_PORTAL"),
                                resultSet.getString("ROL_PORTAL"),
                                resultSet.getInt("ID_ROL_MODULO"),
                                resultSet.getString("ROL_MODULO"),
                                resultSet.getInt("ID_ROL_CARGO"),
                                resultSet.getString("ROL_CARGO")
                        );
                        datosRoles.add(listadoRol);
                    }
                    resultSet.close();
                    response.setDatosRoles(datosRoles);
                }
                response.setMessageDB(callStatement.getString(3));

            }else{
                response.setMessageDB(callStatement.getString(3));
                response.setDatosRoles(datosRoles);
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_ACCESO" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_ACCESO" , "ORACLE", duration2);
            handleSQLException(response,e,"/obtenerRoles");
        }
        return response;
    }

    public DBResponse actRoles(ActRolesUsuResquest resquest)throws SQLException {
        DBResponse response = new DBResponse();
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
        long start = 0;
        start = System.currentTimeMillis();

            try (Connection connection = con.getConnection();
                 CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESO_ROLES(?,?,?,?,?,?)}")) {

                Struct[] structArray = createRoles(resquest.getP_Arr_Roles() , connection);
                ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM", connection);
                ARRAY arrayRoles = new ARRAY(desc, connection, structArray);

                start = System.currentTimeMillis();
                callStatement.setObject(1, resquest.getP_Id_Acceso_App());
                callStatement.setObject(2, arrayRoles);
                callStatement.setString(3, resquest.getP_Usuario());
                callStatement.setString(4, resquest.getP_Modulo());
                callStatement.registerOutParameter(5, Types.VARCHAR);
                callStatement.registerOutParameter(6, Types.INTEGER);
                callStatement.setQueryTimeout(setQuerytimeOutL1);
                callStatement.execute();

                response.setCodeErrorDB(callStatement.getInt(6));
                response.setMessageDB(callStatement.getString(5));

                long duration = System.currentTimeMillis() - start;
                LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESO_ROLES" , "ORACLE", duration);

            } catch (SQLException e) {
                long duration2 = System.currentTimeMillis() - start;
                LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESO_ROLES" , "ORACLE", duration2);
                handleSQLException(response, e,"/actRoles");
            }
        return response;
    }

    private Struct[] createRoles(List<RolesUsuRequestModel> p_Arr_Roles,Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Roles.size()];
        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Roles.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Roles.get(index).getRol(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createRoles" , "JAVA", duration);
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar Sp: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createRoles" , "JAVA", duration2);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }

    public DBResponse actCuentas(ActCuentasUsuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        long start = 0;
        start = System.currentTimeMillis();
        try (Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESOS_CLIENTE(?,?,?,?,?,?)}"); ){

            Struct[] structArray = createCuentas(request.getP_Arr_Cuentas_Usu(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
            ARRAY arrayCuentas = new ARRAY(desc,connection ,structArray);


            start = System.currentTimeMillis();
            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,arrayCuentas);
            callStatement.setString(3 ,request.getP_Usuario());
            callStatement.setString(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESOS_CLIENTE" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_ACCESOS_CLIENTE" , "ORACLE", duration2);
           handleSQLException(response , e,"/actCuentas");
       }
        return response;
    }


    private Struct[] createCuentas(List<CuentasUsuRequestModel> p_Arr_Cuentas_Usu ,Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Cuentas_Usu.size()];
        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Cuentas_Usu.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Cuentas_Usu.get(index).getCuenta(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createCuentas" , "JAVA", duration);

        }catch (SQLException exp) {
            log.error("Excepción al ejecutar procedimiento: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createCuentas" , "JAVA", duration2);

            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }

    public DBResponse eliminarCuentas(EliCuentasUsuRequest request)throws SQLException{
      DBResponse response = new DBResponse();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        long start = 0;
        start = System.currentTimeMillis();
      try (Connection connection = con.getConnection();
      CallableStatement  callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESOS_CLIENTE(?,?,?,?,?,?)}");){

          Struct[] structArray = createEliCuentas(request.getP_Arr_EliCuentas_Usu(), connection);
          ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
          ARRAY arrayElimarCuentas = new ARRAY(desc,connection ,structArray);

          start = System.currentTimeMillis();
          callStatement.setObject(1,request.getP_Id_Acceso_App());
          callStatement.setObject(2,arrayElimarCuentas);
          callStatement.setString(3 ,request.getP_Usuario());
          callStatement.setString(4,request.getP_Modulo());
          callStatement.registerOutParameter(5,Types.VARCHAR);
          callStatement.registerOutParameter(6,Types.INTEGER);
          callStatement.setQueryTimeout(setQuerytimeOutL1);
          callStatement.execute();

          response.setCodeErrorDB(callStatement.getInt(6));
          response.setMessageDB(callStatement.getString(5));

          long duration = System.currentTimeMillis() - start;
          LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESOS_CLIENTE" , "ORACLE", duration);

      }catch (SQLException e){
          long duration2 = System.currentTimeMillis() - start;
          LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESOS_CLIENTE" , "ORACLE", duration2);
         handleSQLException(response,e,"eliminarCuentas");
      }
        return response;
    }


    private Struct[] createEliCuentas(List<EliCuentasUsuRequestModel> p_Arr_EliCuentas_Usu,Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_EliCuentas_Usu.size()];
        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_EliCuentas_Usu.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_EliCuentas_Usu.get(index).getCuenta(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createEliCuentas" , "JAVA", duration);
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createEliCuentas" , "JAVA", duration2);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }

    /**
     *Desbloquear usuario
     * @param request p_Id_Acceso_App / p_Usuario / p_Modulo
     * @return Procedimiento que retorna un mensaje y su codigo de error
     * @throws SQLException
     */
    public DBResponse desbloquearUsuario(DesbloquearUsuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }
        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_DESBLOQUEA_ACCESO(?,?,?,?,?)}"); ){

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setString(2, request.getP_Usuario());
            callStatement.setObject(3, request.getP_Modulo());
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();
            response.setMessageDB(callStatement.getString(4));
            response.setCodeErrorDB(callStatement.getInt(5));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_DESBLOQUEA_ACCESO" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_DESBLOQUEA_ACCESO" , "ORACLE", duration2);
            handleSQLException(response,e,"/desbloquearUsuario");
        }
        return response;
    }


    public DBDatosOrfeoResponse datosOrfeo(DatosOrfeoRequest request)throws SQLException{
        DBDatosOrfeoResponse response = new DBDatosOrfeoResponse();
        List<DatosOrfeoModel> datos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_ORFEO(?,?,?,?)}"); ) {

            callStatement.setObject(1,request.getIdOrfeo());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));
            response.setMessageDB(callStatement.getString(3));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosOrfeoModel listado = new DatosOrfeoModel(
                                resultSet.getString("USUARIO_ORFEO"),
                                resultSet.getString("EMPLEADO"),
                                resultSet.getString("CORREO")
                        );
                        datos.add(listado);
                    }
                    resultSet.close();
                    response.setDatos(datos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_ORFEO" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_ORFEO" , "ORACLE", duration2);
            handleSQLException(response,e,"/datosIdOrfeo");
        }
        return response;
    }

    public DBDatosRelAccRol datosRelAccesoRol(DatosRelRolRequest request)throws SQLException{
        DBDatosRelAccRol response = new DBDatosRelAccRol();
        List<DatosRelAccRolModel> datosResponse = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if (dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ACCESO_ROL(?,?,?,?,?,?)}"); ) {

            callStatement.setObject(1,request.getP_id_acceso());
            callStatement.setObject(2,request.getP_id_rol());
            callStatement.setObject(3,request.getP_modalidad());
            callStatement.registerOutParameter(4, Types.REF_CURSOR);
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(4);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosRelAccRolModel listado = new DatosRelAccRolModel(
                                resultSet.getInt("ID_ACCESO_APP"),
                                resultSet.getString("USUARIO_APP"),
                                resultSet.getString("NOMBRE_USUARIO")
                        );
                        datosResponse.add(listado);
                    }
                    resultSet.close();
                    response.setDatosRelAccRol(datosResponse);
                    response.setMessageDB(callStatement.getString(5));
                }
            }else{
                response.setMessageDB(callStatement.getString(5));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ACCESO_ROL" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ACCESO_ROL" , "ORACLE", duration2);
           handleSQLException(response,e,"/datosRelAccesoRol");
        }
        return response;
    }

    public DBDatosRelRol datosRelRol(DatosRelRolRequest request)throws SQLException{
        DBDatosRelRol response = new DBDatosRelRol();
        List<DatosRelRolModel> datosResponse = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ROL_ACCESO(?,?,?,?,?,?)}");){

            callStatement.setObject(1,request.getP_id_rol());
            callStatement.setObject(2,request.getP_id_acceso());
            callStatement.setObject(3,request.getP_modalidad());
            callStatement.registerOutParameter(4, Types.REF_CURSOR);
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(4);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosRelRolModel listado = new DatosRelRolModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL")
                        );
                        datosResponse.add(listado);
                    }
                    resultSet.close();
                    response.setDatosRelacionadosRol(datosResponse);
                    response.setMessageDB(callStatement.getString(5));
                }
            }else{
                response.setMessageDB(callStatement.getString(5));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ROL_ACCESO" , "ORACLE", duration);
        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ROL_ACCESO" , "ORACLE", duration2);
            handleSQLException(response, e,"/datosRelRol");
        }
        return response;
    }

    public DBResponse insertarRelAccesoRol(InsRelAccesoRolRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        long start = 0;
        start = System.currentTimeMillis();
        try (Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_REL_ACCESO_ROL(?,?,?,?,?,?,?)}"); ) {


            Struct[] structArray = createTableRoles(request.getP_Arr_Rel_Acceso_Rol() , connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_NUM_STATUS",connection);
            ARRAY arrayAccesoRol = new ARRAY(desc,connection ,structArray);

            start = System.currentTimeMillis();
            callStatement.setObject(1,request.getP_id_acceso());
            callStatement.setObject(2,request.getP_id_rol());
            callStatement.setObject(3,arrayAccesoRol);
            callStatement.setString(4,request.getP_Usuario());
            callStatement.setObject(5,request.getP_modulo());
            callStatement.registerOutParameter(6,Types.VARCHAR);
            callStatement.registerOutParameter(7,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(7));
            response.setMessageDB(callStatement.getString(6));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_INS_REL_ACCESO_ROL" , "ORACLE", duration);


        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_INS_REL_ACCESO_ROL" , "ORACLE", duration2);
           handleSQLException(response , e,"/insertarRelAccesoRol");
        }
        return  response;
    }

    private Struct[] createTableRoles( List<RelAccesoRolRequestModel> p_Arr_Rel_Acceso_Rol, Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Rel_Acceso_Rol.size()];
        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Rel_Acceso_Rol.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Rel_Acceso_Rol.get(index).getValor_num(),
                        p_Arr_Rel_Acceso_Rol.get(index).getValor_status(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_NUM_STATUS", obj);
                log.info( structArray[index].toString());
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createTableRoles" , "JAVA", duration);
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createTableRoles" , "JAVA", duration2);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }

    public DBDatosModulo datosModulo(DatosModuloRequest request)throws SQLException{
        DBDatosModulo response = new DBDatosModulo();
        List<DatosModuloModel> datosRolesResponse = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null ){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
             CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_MODULO(?,?,?,?,?)}"); ){

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,request.getIdPortal());
            callStatement.registerOutParameter(3,Types.REF_CURSOR);
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(5));
            response.setMessageDB(callStatement.getString(4));

            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(3);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosModuloModel listado = new DatosModuloModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL")
                        );
                        datosRolesResponse.add(listado);
                    }
                    resultSet.close();
                    response.setDatosModulo(datosRolesResponse);
                    response.setMessageDB(callStatement.getString(4));
                }
                    response.setMessageDB(callStatement.getString(4));
            }else{
                response.setMessageDB(callStatement.getString(4));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_MODULO" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_MODULO" , "ORACLE", duration2);
            handleSQLException(response,e,"/datosModulo");
        }
        return response;

    }

    public DBDatosCargo datosCargo (DatosCargoRequest request){
        DBDatosCargo response = new DBDatosCargo();
        List<DatosCargoModel> responseCargo = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_CARGO(?,?,?,?,?)}")){
            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,request.getIdModulo());
            callStatement.registerOutParameter(3,Types.REF_CURSOR);
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(5));
            if(response.getCodeErrorDB() == 1){
                resultSet = (ResultSet) callStatement.getObject(3);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosCargoModel lista = new DatosCargoModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL")
                        );
                        responseCargo.add(lista);
                    }
                    resultSet.close();
                    response.setCargos(responseCargo);
                }
                response.setMessageDB(callStatement.getString(4));
            }else{
                response.setMessageDB(callStatement.getString(4));
            }

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_CARGO" , "ORACLE", duration);

        }catch (SQLException ex){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_CARGO" , "ORACLE", duration2);
            handleSQLException(response, ex,"/datosCargo");
        }
        return response;
    }

    public DBDatosCliente datosCliente(DatosClienteRequest request){
        DBDatosCliente response = new DBDatosCliente();
        List<DatosClienteModel> reponseCliente = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource ==null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_CLIENTE(?,?,?,?)}")){
            callStatement.setObject(1,request.getIdCliente());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));
            if(response.getCodeErrorDB() == 1 ){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatosClienteModel listado = new DatosClienteModel(
                                resultSet.getInt("ID_CLIENTE"),
                                resultSet.getString("CLIENTE")
                        );
                        reponseCliente.add(listado);
                    }
                    resultSet.close();
                    response.setDatosCliente(reponseCliente);
                }
                response.setMessageDB(callStatement.getString(3));

            }else{
               response.setMessageDB(callStatement.getString(3));
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_CLIENTE" , "ORACLE", duration);
        }catch (SQLException ex){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_INFO_CLIENTE" , "ORACLE", duration2);
            handleSQLException(response,ex,"/datosIdCliente");
        }
        return response;
    }

    public DBResponse eliminarRoles(EliminarRolesUsuRequest request) throws SQLException{
        DBResponse response = new DBResponse();
          OracleDataSource con = new OracleDataSource();
          con.setURL(url);
          con.setUser(user);
          con.setPassword(pass);

        long start = 0;
        start = System.currentTimeMillis();
        try(Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESO_ROLES(?,?,?,?,?,?)}")) {

            Struct[] structArray = createElinarRoles(request.getP_Arr_Roles(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
            ARRAY arrayElimarRoles = new ARRAY(desc,connection ,structArray);

            start = System.currentTimeMillis();
            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,arrayElimarRoles);
            callStatement.setString(3,request.getP_Usuario());
            callStatement.setString(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESO_ROLES" , "ORACLE", duration);

        }catch (SQLException e){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_ACCESO_ROLES" , "ORACLE", duration2);
            handleSQLException(response,e,"/eliminaRoles");
        }
        return response;
    }

    private Struct[] createElinarRoles(List<EliminarRolesRequestModel> p_Arr_Roles ,Connection connection) throws SQLException{
        Struct[] structArray = new  Struct[p_Arr_Roles.size()];
        long start = System.currentTimeMillis();
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);

            for (int index = 0; index < p_Arr_Roles.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Roles.get(index).getRol(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createElinarRoles" , "JAVA", duration);

        } catch (SQLException exp) {
            log.error("Excepción al ejecutar: ", exp);
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("Struct[] createElinarRoles" , "JAVA", duration2);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }

    public DBDatAsignado datAsignado(DatAsignadoRequest request){
        DBDatAsignado response = new DBDatAsignado();
        List<DatAsignadoModel> responseAsignados = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        long start = System.currentTimeMillis();

        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESO_PADRE(?,?,?,?)}")){
            callStatement.setObject(1,request.getP_Id_Acceso_APP());
            callStatement.registerOutParameter(2,Types.REF_CURSOR);
            callStatement.registerOutParameter(3,Types.VARCHAR);
            callStatement.registerOutParameter(4,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(4));
            if(response.getCodeErrorDB() ==1){
                resultSet = (ResultSet) callStatement.getObject(2);
                if(resultSet != null){
                    while (resultSet.next()){
                        DatAsignadoModel listado = new DatAsignadoModel(
                                resultSet.getInt("ID_ACCESO_APP"),
                                resultSet.getString("NOMBRE_USUARIO")
                        );
                        responseAsignados.add(listado);
                    }
                    resultSet.close();
                    response.setAsignados(responseAsignados);
                }
                response.setMessageDB(callStatement.getString(3));
            }else{
                response.setMessageDB(callStatement.getString(3));
            }
            long duration = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESO_PADRE" , "ORACLE", duration);
        }catch (SQLException ex){
            long duration2 = System.currentTimeMillis() - start;
            LogContext.addService("SP: SC_DIST.SPG_ADM_ACCESOS.P_DAT_ACCESO_PADRE" , "ORACLE", duration2);
            handleSQLException(response,ex,"/asignado");
        }
        return  response;
    }



}
