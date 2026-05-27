package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.DBAltaMenu.DBDatosDetMenu;
import com.logis.api.admin.dbresponse.DBAltaMenu.DBDatosMenu;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.AltaMenu.DatMenuRequestModel;
import com.logis.api.admin.model.AltaMenu.DatosDetMenuModel;
import com.logis.api.admin.model.AltaMenu.DatosMenuModel;
import com.logis.api.admin.request.AltaMenuRequest.*;
import lombok.extern.log4j.Log4j2;
import oracle.jdbc.pool.OracleDataSource;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import org.apache.jena.query.Dataset;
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
public class AltaMenuRepo {
    public final JdbcTemplate jdbcTemplate;

    public AltaMenuRepo(JdbcTemplate jdbcTemplate) {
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


    public DBDatosMenu datosMenu(DatosMenuRequest request)throws SQLException{
        DBDatosMenu response = new DBDatosMenu();
        List<DatosMenuModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_MENU(?,?,?,?)}"); ){

            callStatement.setObject(1,request.getP_id_menu());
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
                        DatosMenuModel listado = new DatosMenuModel(
                                resultSet.getInt("ID_MENU"),
                                resultSet.getString("MENU"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setDatosMenu(responseDatos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }
        }catch (SQLException e){
            handleSQLException(response,e,"/datosMenu");
        }
        return response;
    }


    public DBDatosDetMenu datosDetMenu(DatosMenuRequest request)throws SQLException{
        DBDatosDetMenu response = new DBDatosDetMenu();
        List<DatosDetMenuModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }
        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_DET_MENU(?,?,?,?)}");) {

            callStatement.setObject(1,request.getP_id_menu());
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
                        DatosDetMenuModel listado = new DatosDetMenuModel(
                                resultSet.getInt("ID_OPCION"),
                                resultSet.getString("OPCION"),
                                resultSet.getString("TIPO"),
                                resultSet.getInt("NIVEL"),
                                resultSet.getInt("ORDEN"),
                                resultSet.getInt("MENU_PADRE"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setDetMenu(responseDatos);
                    response.setMessageDB(callStatement.getString(3));
                }
            }else{
                response.setMessageDB(callStatement.getString(3));
            }
        }catch (SQLException e){
            handleSQLException(response, e,"/datosMenu");
        }
        return response;
    }


    public DBResponse insertarMenu(InsertarMenuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        try (Connection connection = con.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_MENU_ROL(?,?,?,?,?,?)}");){


            Struct[] structArray = createTableRoles(request.getP_Arr_Opciones(),connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_NUM_STATUS",connection);
            ARRAY arrayOpciones = new ARRAY(desc,connection ,structArray);


            callStatement.setString(1,request.getP_menu());
            callStatement.setObject(2,arrayOpciones);
            callStatement.setString(3,request.getP_Usuario());
            callStatement.setObject(4,request.getP_modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setMessageDB(callStatement.getString(5));
            response.setCodeErrorDB(callStatement.getInt(6));

        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return  response;
    }

    private Struct[] createTableRoles(List<DatMenuRequestModel> p_Arr_Opciones , Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Opciones.size()];
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);

            for (int index = 0; index < p_Arr_Opciones.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Opciones.get(index).getValor_num(),
                        p_Arr_Opciones.get(index).getValor_status(),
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


    public DBResponse insMenu(InsMenuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }
        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_MENU(?,?,?,?,?)}");){

            callStatement.setString(1,request.getP_menu());
            callStatement.setString(2,request.getP_Usuario());
            callStatement.setString(3,request.getP_modulo());
            callStatement.registerOutParameter(4,Types.VARCHAR);
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setMessageDB(callStatement.getString(4));
            response.setCodeErrorDB(callStatement.getInt(5));

        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;
    }

    public DBResponse actMenu(ActMenuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_MENU(?,?,?,?,?,?,?)}"); ){

            callStatement.setInt(1,request.getP_id_menu());
            callStatement.setString(2,request.getP_menu());
            callStatement.setInt(3,request.getP_status());
            callStatement.setString(4,request.getP_Usuario());
            callStatement.setString(5,request.getP_modulo());
            callStatement.registerOutParameter(6,Types.VARCHAR);
            callStatement.registerOutParameter(7,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setMessageDB(callStatement.getString(6));
            response.setCodeErrorDB(callStatement.getInt(7));
        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;
    }

    public DBResponse insDetMenu(InsDetMenuRequest request)throws SQLException{
        DBResponse response = new DBResponse();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_DET_MENU(?,?,?,?,?,?,?,?)}"); ) {

            callStatement.setInt(1,request.getP_id_menu());
            callStatement.setInt(2,request.getP_id_producto());
            callStatement.setString(3,request.getP_tipo_menu());
            callStatement.setObject(4,request.getP_id_det_menu());
            callStatement.setString(5,request.getP_Usuario());
            callStatement.setString(6,request.getP_modulo());
            callStatement.registerOutParameter(7,Types.VARCHAR);
            callStatement.registerOutParameter(8,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setMessageDB(callStatement.getString(7));
            response.setCodeErrorDB(callStatement.getInt(8));
        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;
    }



}
