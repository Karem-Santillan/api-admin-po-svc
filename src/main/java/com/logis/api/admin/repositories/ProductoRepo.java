package com.logis.api.admin.repositories;

import com.logis.api.admin.dbresponse.DBProductos.*;
import com.logis.api.admin.model.Productos.DatPerProdModel;
import com.logis.api.admin.model.Productos.DatTiposPermisosModel;
import com.logis.api.admin.model.Productos.DatosProductosModel;
import com.logis.api.admin.request.ProductosRequest.*;
import lombok.extern.log4j.Log4j2;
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
public class ProductoRepo {
    public final JdbcTemplate jdbcTemplate;

    public ProductoRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private ResultSet resultSet;

    @Value("${api.db.setquery.timeout.lv1}")
    private Integer setQuerytimeOutL1;

   /*
    @Value("${api.db.setquery.timeout.lv2}")
    private String setqueryTimeOutL2;
    @Value("${api.db.setquery.timeout.lv3}")
    private String setqueryTimeOutL3;
    */


    public DBDatosProductos datosProductos(DatosProductoRequest request)throws SQLException {
        DBDatosProductos response = new DBDatosProductos();
        List<DatosProductosModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_PRODUCTOS(?,?,?,?)}");){

            callStatement.setObject(1,request.getP_id_prod());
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
                        DatosProductosModel listado = new DatosProductosModel(
                                resultSet.getInt("ID_PRODUCTO"),
                                resultSet.getString("PRODUCTO"),
                                resultSet.getString("TITULO"),
                                resultSet.getString("DESCRIPCION"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setProductos(responseDatos);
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

    public DBInsProducto insProductos(InsProductoRequest request)throws SQLException{
        DBInsProducto response = new DBInsProducto();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_PRODUCTOS(?,?,?,?,?,?,?,?)}"); ){

            callStatement.setString(1,request.getP_producto());
            callStatement.setString(2,request.getP_titulo());
            callStatement.setString(3,request.getP_descripcion());
            callStatement.setString(4,request.getP_usuario());
            callStatement.setString(5,request.getP_modulo());
            callStatement.registerOutParameter(6,Types.INTEGER);
            callStatement.registerOutParameter(7,Types.VARCHAR);
            callStatement.registerOutParameter(8,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(8));
            response.setP_id_producto_generado(callStatement.getInt(6));
            response.setMessageDB(callStatement.getString(7));
        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;

    }


    public DBDatPermisosProducto datPermisosProd(DatPerProdRequest request)throws SQLException {
        DBDatPermisosProducto response = new DBDatPermisosProducto();
        List<DatPerProdModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_PERMISOS_PRODUCTO(?,?,?,?)}"); ) {

            callStatement.setObject(1,request.getP_Id_Produto());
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
                        DatPerProdModel listado = new DatPerProdModel(
                                resultSet.getInt("ID_PERMISO"),
                                resultSet.getString("PERMISO"),
                                resultSet.getInt("ID_TIPO_PERMISO"),
                                resultSet.getString("DESC_TIPO_PERMISO"),
                                resultSet.getInt("ID_PRODUCTO"),
                                resultSet.getString("PRODUCTO"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setPermisos_productos(responseDatos);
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

    public DBDaTiposPermisos daTiposPermisos(DaTiposPermiRequest request)throws SQLException {
        DBDaTiposPermisos response = new DBDaTiposPermisos();
        List<DatTiposPermisosModel> responseDatos = new ArrayList<>();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try(Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_DAT_TIPOS_PERMISOS(?,?,?,?)}");) {

            callStatement.setObject(1,request.getP_id_tipo_per());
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
                        DatTiposPermisosModel listado = new DatTiposPermisosModel(
                                resultSet.getInt("ID_TIPO_PERMISO"),
                                resultSet.getString("DESCRIPCION"),
                                resultSet.getInt("STATUS")
                        );
                        responseDatos.add(listado);
                    }
                    resultSet.close();
                    response.setTipos_Permisos(responseDatos);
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

    public DBInsPermisos insPermisos(InsPermisoRequest request)throws SQLException{
        DBInsPermisos response = new DBInsPermisos();
        DataSource dataSource = jdbcTemplate.getDataSource();

        if(dataSource == null){
            response.setMessageDB(ERROR_BD);
            response.setCodeErrorDB(0);
            return response;
        }

        try (Connection connection = dataSource.getConnection();
        CallableStatement callStatement = connection.prepareCall("{CALL SC_DIST.SPG_ADM_ACCESOS.P_INS_PERMISOS_PRODUCTO(?,?,?,?,?,?,?)}");){

            callStatement.setInt(1,request.getP_id_tipo_per());
            callStatement.setInt(2,request.getP_id_producto());
            callStatement.setString(3,request.getP_usuario());
            callStatement.setString(4,request.getP_modulo());
            callStatement.registerOutParameter(5,Types.INTEGER);
            callStatement.registerOutParameter(6,Types.VARCHAR);
            callStatement.registerOutParameter(7,Types.INTEGER);
            callStatement.setQueryTimeout(setQuerytimeOutL1);
            callStatement.execute();

            response.setCodeErrorDB(callStatement.getInt(7));
            response.setP_id_producto_generado(callStatement.getInt(5));
            response.setMessageDB(callStatement.getString(6));

        }catch (SQLException e){
            handleSQLException(response,e,"");
        }
        return response;
    }


}
