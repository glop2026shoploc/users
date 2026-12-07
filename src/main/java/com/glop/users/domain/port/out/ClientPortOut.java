package com.glop.users.domain.port.out;

import com.glop.users.domain.model.ClientModel;
import com.glop.users.domain.model.UserModel;

import java.util.Optional;
import java.util.UUID;

public interface ClientPortOut {

    ClientModel create(ClientModel clientModel);

    boolean existsByUser(UUID userId);

    /** Profil client de l'utilisateur, vide s'il n'est pas client. */
    Optional<UserModel.UserClientModel> findUserClientByUserId(UUID userId);
}
