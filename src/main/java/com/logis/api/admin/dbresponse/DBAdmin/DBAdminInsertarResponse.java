package com.logis.api.admin.dbresponse.DBAdmin;

import com.logis.api.admin.dbresponse.DBResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@Data
@NoArgsConstructor
public class DBAdminInsertarResponse extends DBResponse {
    private Integer p_id_acceso_app;
}
