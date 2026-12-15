package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.address.CityModel;
import com.glop.users.out.jpadata.entity.CityEntity;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class CityMapperTest {
    private final CityMapper mapper = new CityMapperImpl();

    @Test
    void testToCityModelShouldMapIdAndNameWithoutCountry() {
        UUID cityId = UUID.randomUUID();
        CityEntity entity = new CityEntity();
        entity.setCityId(cityId);
        entity.setName("Lille");
        entity.setZipCode("59000");

        CityModel model = mapper.toCityModel(entity);

        assertThat(model.getId()).isEqualTo(cityId);
        assertThat(model.getName()).isEqualTo("Lille");
        assertThat(model.getCountry()).isNull();
    }

    @Test
    void testToCityModelShouldReturnNullForNullEntity() {
        assertThat(mapper.toCityModel(null)).isNull();
    }
}
