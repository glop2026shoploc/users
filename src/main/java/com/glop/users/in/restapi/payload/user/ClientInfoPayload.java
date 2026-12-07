package com.glop.users.in.restapi.payload.user;

import lombok.Data;

import java.util.UUID;

@Data
public class ClientInfoPayload {
    private UUID cityId;
    private String cityName;
}
