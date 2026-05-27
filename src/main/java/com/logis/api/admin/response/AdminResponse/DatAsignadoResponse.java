package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.DatAsignadoModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatAsignadoResponse extends ApiResponse {
    List<DatAsignadoModel> asignados;
}
