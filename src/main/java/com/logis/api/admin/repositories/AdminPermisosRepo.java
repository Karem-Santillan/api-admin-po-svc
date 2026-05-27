package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.DBAdminPermisos.DBRelRolPermisos;
import com.logis.api.admin.dbresponse.DBAdmin.DBDatosModulo;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.AdminPermisos.RelRolPermisoRequestModel;
import com.logis.api.admin.model.AdminPermisos.RelaRolPermisosModel;
import com.logis.api.admin.model.Admin.DatosModuloModel;
import com.logis.api.admin.request.AdminPermsosRequest.ActRelRolPermisoRequest;
import com.logis.api.admin.request.AdminPermsosRequest.RelaRolPermisosRequest;
import com.logis.api.admin.request.AdminPermsosRequest.DatosModuloRequest;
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
public class AdminPermisosRepo {

    public final JdbcTemplate jdbcTemplate;

    public AdminPermisosRepo(JdbcTemplate jdbcTemplate) {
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



    public DBRelRolPermisos relRolPermisos(RelaRolPermisosRequest request)throws SQLException{
        DBRelRolPermisos response = new DBRelRolPermisos();
        List<RelaRolPermisosModel> reponseRol = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();
        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_CORE_ACCESOS.P_DAT_REL_ROL_PERMISOS(?,?,?,?,?,?)}"); ){

            callStatement.setInt(1,request.getP_id_Rol_1());
            callStatement.setInt(2,request.getP_id_Rol_2());
            callStatement.setInt(3,request.getP_id_Rol_3());
            callStatement.registerOutParameter(4,Types.REF_CURSOR);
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
                        RelaRolPermisosModel listado = new RelaRolPermisosModel(
                                resultSet.getInt("ID_PERMISO"),
                                resultSet.getString("PERMISO"),
                                resultSet.getInt("STATUS")
                        );
                        reponseRol.add(listado);
                    }
                    resultSet.close();
                    response.setRelacionRol(reponseRol);
                    response.setMessageDB(callStatement.getString(5));
                }else{
                    response.setMessageDB(callStatement.getString(5));
                }
            }
        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;
    }

    public DBResponse actRelRolPermiso(ActRelRolPermisoRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        try (Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_CORE_ACCESOS.P_ACT_REL_ROL_PERMISOS(?,?,?,?,?,?)}");){

            Struct[] structArray = createRelacionRolPermisos(request.getP_Arr_Permisos(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_NUM_STATUS",connection);
            ARRAY arrayRolesPermisos = new ARRAY(desc,connection ,structArray);


            callStatement.setInt(1,request.getP_id_Rol());
            callStatement.setObject(2,arrayRolesPermisos);
            callStatement.setObject(3,request.getP_Usuario());
            callStatement.setObject(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

        } catch  (SQLException e){
            handleSQLException(response, e,"");
        }
        return response;
    }


    private Struct[] createRelacionRolPermisos(List<RelRolPermisoRequestModel> p_Arr_Permisos , Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Permisos.size()];
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);

            for (int index = 0; index < p_Arr_Permisos.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Permisos.get(index).getValor_Num(),
                        p_Arr_Permisos.get(index).getValor_status(),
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

}
