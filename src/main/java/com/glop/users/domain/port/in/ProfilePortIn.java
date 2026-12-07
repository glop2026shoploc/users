package com.glop.users.domain.port.in;

import com.glop.users.domain.model.UserModel;

import java.util.UUID;

public interface ProfilePortIn {

    UserModel getUserInformation(UUID userId);

}
