package com.logis.api.admin.dbresponse.DBReportesAcceso;

import com.logis.api.admin.dbresponse.DBResponse;
import com.logis.api.admin.model.ReportesAcceso.ReportesDemandaModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBReportesDemanda extends DBResponse {
    private List<ReportesDemandaModel> reportesDemanda;
}
