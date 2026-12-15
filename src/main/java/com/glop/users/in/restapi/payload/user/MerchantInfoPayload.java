package com.glop.users.in.restapi.payload.user;

import com.glop.users.in.restapi.payload.address.AddressPayload;
import lombok.Data;

import java.util.UUID;

@Data
public class MerchantInfoPayload {
    private UUID shopId;
    /** OWNER ou EMPLOYEE. */
    private String employeeRole;
    private AddressPayload addressPayload;
}
