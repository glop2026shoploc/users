package com.glop.users.domain.port.out;

import com.glop.users.domain.model.EmployeeModel;

import java.util.Optional;
import java.util.UUID;

public interface EmployeePortOut {
    /** Rattachement magasin de l'utilisateur, vide s'il n'est pas commerçant. */
    Optional<EmployeeModel> findEmployeeByUserId(UUID userId);
}
