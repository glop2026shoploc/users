package com.glop.users.domain.port.out;

import java.net.URL;
import java.util.UUID;

public interface UserImagePortOut {
    /** URL de l'avatar de l'utilisateur, {@code null} si indisponible. */
    URL getUserImageUrl(UUID userId);
}
