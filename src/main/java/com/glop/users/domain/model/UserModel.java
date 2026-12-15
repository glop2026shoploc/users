package com.glop.users.domain.model;

import com.glop.users.domain.model.address.CityModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.URL;
import java.util.List;
import java.util.UUID;

@Data
public class UserModel {
    UUID userId;
    String email;
    String firstName;
    String lastName;
    String password;
    String encodedPassword;

    boolean dataUsageConsent;

    /* Informations de profil, renseignées uniquement par le service profil. */
    private URL userImageUrl;
    private List<UserRole> roles;
    private UserClientModel userClientModel;
    private UserAdminModel userAdminModel;
    private EmployeeModel userMerchantModel;

    /** Profil client (sans référence vers l'utilisateur pour éviter les cycles equals/toString). */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserClientModel {
        private UUID clientId;
        private CityModel cityModel;
    }

    /** Profil administrateur. */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserAdminModel {
        private UUID adminId;
        private CityModel cityModel;
    }
}
