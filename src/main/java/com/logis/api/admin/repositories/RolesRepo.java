package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.dbresponse.DBRoles.*;
import com.logis.api.admin.model.Roles.DatRelRolMenuModel;
import com.logis.api.admin.model.Roles.DatosRolesGralModel;
import com.logis.api.admin.model.Roles.DatosTiposRolesModel;
import com.logis.api.admin.model.Roles.RolHijoRequestModel;
import com.logis.api.admin.request.RolesRequest.*;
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
public class RolesRepo {

    public final JdbcTemplate jdbcTemplate;

    public RolesRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private ResultSet resultSet;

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


    public DBDatosRolesGral datosRolesGral(DatosRolesGralRequest request)throws SQLException {
        DBDatosRolesGral response = new DBDatosRolesGral();
        List<DatosRolesGralModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_ROLES_GRAL(?,?,?,?)}");){

            callStatement.setObject(1,request.getP_id_rol());
            callStatement.registerOutParameter(2, Types.REF_CURSOR);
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
                        DatosRolesGralModel listado = new DatosRolesGralModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL"),
                                resultSet.getInt("ID_TIPO_ROL"),
                                resultSet.getString("DESCRIPCION"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setRolesGral(responseDatos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }

        }catch (SQLException e){
            handleSQLException(response ,e,"");
        }
        return response;
    }


    public DBDatTiposRoles datTiposRoles(DatTiposRolesRequest request)throws SQLException {
        DBDatTiposRoles response = new DBDatTiposRoles();
        List<DatosTiposRolesModel>  responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null) {
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }


        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_TIPOS_ROLES(?,?,?,?)}"); ) {

            callStatement.setObject(1,request.getP_id_tipo_rol());
            callStatement.registerOutParameter(2, Types.REF_CURSOR);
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
                        DatosTiposRolesModel listado = new DatosTiposRolesModel(
                                resultSet.getInt("ID_TIPO_ROL"),
                                resultSet.getString("DESCRIPCION"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setTiposRoles(responseDatos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }
        }catch (SQLException e){
            handleSQLException(response ,e,"");
        }
        return response;
    }

    public DBInsertaRoles insertaRoles(InsertaRolesRequest request)throws SQLException{
        DBInsertaRoles response = new DBInsertaRoles();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }


        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_ROLES(?,?,?,?,?,?,?)}"); ) {

            callStatement.setString(1, request.getP_rol());
            callStatement.setInt(2, request.getP_id_tipo_rol());
            callStatement.setString(3, request.getP_usuario());
            callStatement.setString(4, request.getP_modulo());
            callStatement.registerOutParameter(5, Types.INTEGER);
            callStatement.registerOutParameter(6, Types.VARCHAR);
            callStatement.registerOutParameter(7, Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(7));
            response.setP_id_rol_generado(callStatement.getInt(5));
            response.setMessageDB(callStatement.getString(6));

        }catch (SQLException e){
           handleSQLException(response,e,"");
        }
        return response;
    }

    public DBInsRolesJerarquia insRolesJerarquia(InsRolesJerarRequest request)throws SQLException{
        DBInsRolesJerarquia response = new DBInsRolesJerarquia();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        try (Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_ROLES_JERARQUIA(?,?,?,?,?,?,?)}");){

            Struct[] structArray = createRolHijo(request.getP_Arr_Rol_Hijo(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_NUM_STATUS", connection);
            ARRAY arrayRoles = new ARRAY(desc,connection ,structArray);


            callStatement.setInt(1,request.getP_id_rol_padre());
            callStatement.setObject(2,arrayRoles);
            callStatement.setObject(3,request.getP_Usuario());
            callStatement.setObject(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.registerOutParameter(6,Types.VARCHAR);
            callStatement.registerOutParameter(7,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(7));
            response.setMessageDB(callStatement.getString(6));
            response.setP_id_rol_jer_generado(callStatement.getInt(5));

        } catch  (SQLException e){
           handleSQLException(response,e,"");
        }
        return response;
    }


    private Struct[] createRolHijo(List<RolHijoRequestModel> p_Arr_Rol_Hijo, Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Rol_Hijo.size()];
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Rol_Hijo.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Rol_Hijo.get(index).getValor_Num(),
                        p_Arr_Rol_Hijo.get(index).getValor_status(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_NUM_STATUS", obj);
                log.info( structArray[index].toString());
            }
            log.info(structArray.toString());
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar: ", exp);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }


    public DBDatRelRolMenu datRelRolMenu(DatRelRolMenuRequest request)throws SQLException {
        DBDatRelRolMenu response = new DBDatRelRolMenu();
        List<DatRelRolMenuModel>  responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_REL_ROL_MENU(?,?,?,?)}"); ){

            callStatement.setObject(1,request.getP_id_rol());
            callStatement.registerOutParameter(2, Types.REF_CURSOR);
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
                        DatRelRolMenuModel listado = new DatRelRolMenuModel(
                                resultSet.getInt("ID_ROL"),
                                resultSet.getString("ROL"),
                                resultSet.getInt("ID_MENU"),
                                resultSet.getString("MENU"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setDatosRelMenu(responseDatos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }

        }catch (SQLException e){
           handleSQLException(response,e,"");
        }
        return response;
    }


    public DBResponse insRelRolMenu(InsRelRolMenuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_REL_ROL_MENU(?,?,?,?,?,?)}"); ){

            callStatement.setObject(1,request.getP_id_rol());
            callStatement.setInt(2,request.getP_id_menu());
            callStatement.setString(3,request.getP_usuario());
            callStatement.setString(4,request.getP_modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

        }catch (SQLException e){
            handleSQLException(response ,e,"");
        }
        return response;
    }


}
