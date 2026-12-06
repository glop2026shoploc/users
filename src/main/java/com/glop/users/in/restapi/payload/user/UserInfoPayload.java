package com.glop.users.in.restapi.payload.user;

import lombok.Data;

import java.net.URL;
import java.util.List;
import java.util.UUID;

/** Profil de l'utilisateur connecté ; les blocs par rôle sont {@code null} si le rôle est absent. */
@Data
public class UserInfoPayload {
    private UUID userId;
    private URL userImageUrl;
    private String firstName;
    private String lastName;
    private String email;
    private List<UserRoleEnum> roles;

    private ClientInfoPayload clientInfo;
    private MerchantInfoPayload merchantInfo;
    private AdminInfoPayload adminInfo;
}
