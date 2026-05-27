package com.logis.api.admin.controller;

import com.logis.api.admin.request.AdminRequest.EliCuentasUsuRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.ActReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.EliminarReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.ReportesDemandaRequest;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.ReportesAccesoResponse.ReportesDemandaResponse;
import com.logis.api.admin.services.impl.ReportesAccesoServiceImpl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

@Log4j2
@RestController
@RequestMapping("/apiadmin")
public class ReportesAccesoController {

    @Autowired
    private ReportesAccesoServiceImpl reportesAccesoService;

    @PostMapping(path = "/actReportes",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> actReportes (@RequestBody ActReportesRequest request) throws SQLException {
        log.info("INICIA EL PROCESO DE ACTUALIZACION DE REPORTES");
        log.info(request.toString());
        ApiResponse response = reportesAccesoService.actReportes(request);
        log.info("Response Actualizacion Reporte: " + response.getMessage());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path="/eliminarReportes",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse>eliminarReportes(@RequestBody EliminarReportesRequest request)throws SQLException{
        log.info("INICIA EL PROCESO DE ELIMINACION DE REPORTES");
        log.info(request.toString());
        ApiResponse response = reportesAccesoService.eliminarReportes(request);
        log.info("Response Eliminar Reportes:" + response.getMessage());
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }

    @PostMapping(path="/reportesDemanda",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ReportesDemandaResponse>reportesDemanda(@RequestBody ReportesDemandaRequest request)throws SQLException{
        log.info("INICIA EL PROCESO DE DATOS DE REPORTES DEMANDA");
        log.info(request.toString());
        ReportesDemandaResponse response = reportesAccesoService.reportesDemanda(request);
        log.info("Response Reportes Demananda:" + response.getMessage());
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getCodeApi()));
    }




}
