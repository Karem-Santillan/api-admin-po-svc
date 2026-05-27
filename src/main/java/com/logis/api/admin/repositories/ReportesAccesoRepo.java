package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.DBReportesAcceso.DBReportesDemanda;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.Admin.EliCuentasUsuRequestModel;
import com.logis.api.admin.model.ReportesAcceso.EliminarRepoRequestModel;
import com.logis.api.admin.model.ReportesAcceso.ReportesDemandaModel;
import com.logis.api.admin.model.ReportesAcceso.ReportesRequestModel;
import com.logis.api.admin.request.ReportesAccesoRequest.ActReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.EliminarReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.ReportesDemandaRequest;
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
public class ReportesAccesoRepo {

    public final JdbcTemplate jdbcTemplate;

    public ReportesAccesoRepo(JdbcTemplate jdbcTemplate){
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

    public DBResponse actReportes (ActReportesRequest request) throws SQLException{
        DBResponse response = new DBResponse();

        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        try (Connection connection = con.getConnection();
             CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_REL_REPORTES_ACCESOS(?,?,?,?,?,?)}")){

            Struct[] structArray = createReportes(request.getP_Arr_Reportes(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
            ARRAY arrayReportes = new ARRAY(desc,connection ,structArray);

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,arrayReportes);
            callStatement.setString(3 ,request.getP_Usuario());
            callStatement.setString(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));


        }catch (SQLException ex){
            handleSQLException(response, ex,"/actReportes");
        }
        return response;
    }


    private Struct[] createReportes(List<ReportesRequestModel> p_Arr_Reportes , Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Reportes.size()];
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Reportes.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Reportes.get(index).getReporte(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
                log.info( structArray[index].toString());
            }
            log.info(structArray.toString());
        }catch (SQLException exp) {
            log.error("Excepción al ejecutar procedimiento: ", exp);
            exp.printStackTrace();
            throw exp;
        }
        return structArray;
    }


    public DBResponse eliminarReportes(EliminarReportesRequest request)throws SQLException{
        DBResponse response = new DBResponse();

        OracleDataSource con = new OracleDataSource();
        con.setURL(url);
        con.setUser(user);
        con.setPassword(pass);

        try (Connection connection = con.getConnection();
             CallableStatement  callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_ACT_CAN_REL_REPORTES_ACCESOS(?,?,?,?,?,?)}");){

            Struct[] structArray = createEliReportes(request.getP_Arr_Reportes(), connection);
            ArrayDescriptor desc = ArrayDescriptor.createDescriptor("SC_DIST.TYP_ROW_VALOR_NUM",connection);
            ARRAY arrayEliminarReportes = new ARRAY(desc,connection ,structArray);

            callStatement.setObject(1,request.getP_Id_Acceso_App());
            callStatement.setObject(2,arrayEliminarReportes);
            callStatement.setString(3 ,request.getP_Usuario());
            callStatement.setString(4,request.getP_Modulo());
            callStatement.registerOutParameter(5,Types.VARCHAR);
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(5));

        }catch (SQLException e){
            handleSQLException(response,e,"/eliminarReportes");
        }
        return response;
    }


    private Struct[] createEliReportes(List<EliminarRepoRequestModel> p_Arr_Reportes, Connection connection) throws SQLException {
        Struct[] structArray = new Struct[p_Arr_Reportes.size()];
        try {
            OracleDataSource con = new OracleDataSource();
            con.setURL(url);
            con.setUser(user);
            con.setPassword(pass);
            for (int index = 0; index < p_Arr_Reportes.size(); index++) {
                Object[] obj = new Object[]{
                        p_Arr_Reportes.get(index).getReporte(),
                };
                structArray[index] = connection.createStruct("SC_DIST.TYP_TAB_VALOR_NUM", obj);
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

    public DBReportesDemanda reportesDemanda(ReportesDemandaRequest request){
        DBReportesDemanda response = new DBReportesDemanda();
        List<ReportesDemandaModel> responseReportes = new ArrayList<>();

        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_REPORTES_DEMANDA(?,?,?,?)}")){

            callStatement.setObject(1,request.getP_Id_reporte());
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
                        ReportesDemandaModel listado = new ReportesDemandaModel(
                                resultSet.getInt("ID_REPORTE"),
                                resultSet.getString("REPORTE")
                        );
                        responseReportes.add(listado);
                    }
                    resultSet.close();
                    response.setMessageDB(callStatement.getString(3));
                    response.setReportesDemanda(responseReportes);
                }
                response.setMessageDB(callStatement.getString(3));
            }else{
                response.setMessageDB(callStatement.getString(3));
                response.setReportesDemanda(responseReportes);
            }

        } catch (SQLException ex) {
            handleSQLException(response,ex,"/reportesDemanda");
        }
        return  response;
    }
}
