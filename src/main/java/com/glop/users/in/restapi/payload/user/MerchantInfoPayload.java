package com.glop.users.in.restapi.payload.user;

import lombok.Data;

import java.util.UUID;

@Data
public class MerchantInfoPayload {
    private UUID shopId;
    /** OWNER ou EMPLOYEE. */
    private String employeeRole;
}
