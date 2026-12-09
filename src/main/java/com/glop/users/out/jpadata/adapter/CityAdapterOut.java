package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.address.CityModel;
import com.glop.users.domain.port.out.CityPortOut;
import com.glop.users.out.jpadata.mapper.CityMapper;
import com.glop.users.out.jpadata.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;
@Component
@RequiredArgsConstructor
public class CityAdapterOut implements CityPortOut {
    private final CityRepository cityRepository;
    private final CityMapper cityMapper;

    @Override
    public Optional<CityModel> findById(UUID cityId) {
        return cityRepository.findById(cityId).map(cityMapper::toCityModel);
    }
}
