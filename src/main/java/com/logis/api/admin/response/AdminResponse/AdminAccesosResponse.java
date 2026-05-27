package com.logis.api.admin.response.AdminResponse;

import com.logis.api.admin.model.Admin.AdminModel;
import com.logis.api.admin.response.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@Data
@NoArgsConstructor
public class AdminAccesosResponse extends ApiResponse {
    List<AdminModel> dataAccesos;
}
