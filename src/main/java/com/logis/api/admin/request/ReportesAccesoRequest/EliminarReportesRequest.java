package com.logis.api.admin.request.ReportesAccesoRequest;

import com.logis.api.admin.model.ReportesAcceso.EliminarRepoRequestModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EliminarReportesRequest {
    private Integer p_Id_Acceso_App;
    private List<EliminarRepoRequestModel> p_Arr_Reportes;
    private String p_Usuario;
    private String p_Modulo;
}
