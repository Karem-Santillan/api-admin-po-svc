package com.logis.api.admin.services;

import com.logis.api.admin.request.ReportesAccesoRequest.ActReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.EliminarReportesRequest;
import com.logis.api.admin.request.ReportesAccesoRequest.ReportesDemandaRequest;
import com.logis.api.admin.response.ApiResponse;
import com.logis.api.admin.response.ReportesAccesoResponse.ReportesDemandaResponse;

import java.sql.SQLException;

public interface ReportesAccesoService {

    ApiResponse actReportes (ActReportesRequest request) throws SQLException;

    ApiResponse eliminarReportes(EliminarReportesRequest request) throws SQLException;

    ReportesDemandaResponse reportesDemanda(ReportesDemandaRequest request);
}
