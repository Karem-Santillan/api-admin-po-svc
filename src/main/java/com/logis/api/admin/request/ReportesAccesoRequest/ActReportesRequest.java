package com.logis.api.admin.request.ReportesAccesoRequest;

import com.logis.api.admin.model.ReportesAcceso.ReportesRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActReportesRequest {
    private Integer  p_Id_Acceso_App;
    private List<ReportesRequestModel> p_Arr_Reportes;
    private String  p_Usuario;
    private String p_Modulo;
}
