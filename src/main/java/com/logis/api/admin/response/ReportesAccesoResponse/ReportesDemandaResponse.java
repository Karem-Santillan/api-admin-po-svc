package com.logis.api.admin.response.ReportesAccesoResponse;

import com.logis.api.admin.model.ReportesAcceso.ReportesDemandaModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportesDemandaResponse extends ApiResponse {
    private List<ReportesDemandaModel> reportesDemanda;
}
