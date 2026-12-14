package com.glop.users.domain.port.out;

import com.glop.users.domain.model.address.CityModel;

import java.util.Optional;
import java.util.UUID;

public interface CityPortOut {
    Optional<CityModel> findById(UUID cityId);
}
