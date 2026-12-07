package com.glop.users.domain.port.out;

import com.glop.users.domain.model.UserModel;

import java.util.Optional;
import java.util.UUID;

public interface AdminPortOut {
    /** Profil admin de l'utilisateur, vide s'il n'est pas administrateur. */
    Optional<UserModel.UserAdminModel> findAdminByUserId(UUID userId);
}
