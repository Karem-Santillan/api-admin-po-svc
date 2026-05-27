package com.logis.api.admin.services.impl;

import com.logis.api.admin.dbresponse.DBReportesAcceso.DBReportesDemanda;
import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.repositories.ReportesAccesoRepo;
import com.logis.api.admin.request.ReportesAccesoRequest.ActReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.EliminarReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.ReportesDemandaRequest;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.ReportesAccesoResponse.ReportesDemandaResponse;
import com.logis.api.admin.services.ReportesAccesoService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

import static com.logis.api.admin.utils.DBUtils.validatorErrorBD;

@Service
@Log4j2
public class ReportesAccesoServiceImpl implements ReportesAccesoService {

    @Autowired
    private ReportesAccesoRepo reportesAccesoRepo;

    public ApiResponse actReportes(ActReportesRequest request) throws SQLException {
        ApiResponse response = new ApiResponse();
        try {
            DBResponse actReportes = reportesAccesoRepo.actReportes(request);
            if(actReportes.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(actReportes,actReportes.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(actReportes,actReportes.getCodeErrorDB(),true,0));
            }
            response.setStatus(actReportes.getCodeErrorDB() == 200 || actReportes.getCodeErrorDB() == 201 );
            response.setMessage(actReportes.getMessageDB());

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ApiResponse eliminarReportes(EliminarReportesRequest request)throws SQLException{
        ApiResponse response = new ApiResponse();
        try {
            DBResponse eliminarReportes = reportesAccesoRepo.eliminarReportes(request);

            if(eliminarReportes.getCodeErrorDB() == 1){
                response.setCodeApi(validatorErrorBD(eliminarReportes,eliminarReportes.getCodeErrorDB(),true,0));
            }else{
                response.setCodeApi(validatorErrorBD(eliminarReportes,eliminarReportes.getCodeErrorDB(),true,0));
            }

            response.setStatus(eliminarReportes.getCodeErrorDB() == 200 || eliminarReportes.getCodeErrorDB() == 201);
            response.setMessage(eliminarReportes.getMessageDB());

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public ReportesDemandaResponse reportesDemanda(ReportesDemandaRequest request){
        ReportesDemandaResponse response = new ReportesDemandaResponse();
        try {
            DBReportesDemanda reportesDemanda= reportesAccesoRepo.reportesDemanda(request);

            if(reportesDemanda.getCodeErrorDB() == 1){
                boolean condition = !reportesDemanda.getReportesDemanda().isEmpty();
                response.setCodeApi(validatorErrorBD(reportesDemanda,reportesDemanda.getCodeErrorDB(),condition,1));
            }else{
                response.setCodeApi(validatorErrorBD(reportesDemanda,reportesDemanda.getCodeErrorDB(),true,1));
            }
            response.setReportesDemanda(reportesDemanda.getReportesDemanda());
            response.setMessage(reportesDemanda.getMessageDB());
            response.setStatus(reportesDemanda.getCodeErrorDB() == 200 || reportesDemanda.getCodeErrorDB() == 201);


        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return response;
    }
}
