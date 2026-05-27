package com.logis.api.admin.dbresponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DBResponse {
    private Integer codeErrorDB;
    private String messageDB;
}
