package com.glop.users.in.restapi.mapper;

import com.glop.users.domain.model.address.AddressModel;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.in.restapi.payload.address.AddressPayload;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class AddressMapperTest {
    private final AddressMapper mapper = new AddressMapperImpl();

    @Test
    void testToAddressPayloadShouldExposeCityIdAndName() {
        UUID cityId = UUID.randomUUID();
        AddressModel address = AddressModel.builder()
                .road("rue Nationale").number("12").complement("Bât. B")
                .cityModel(CityModel.builder().id(cityId).name("Lille").build())
                .latitude(50.63).longitude(3.06)
                .build();

        AddressPayload payload = mapper.toAddressPayload(address);

        assertThat(payload.getRoad()).isEqualTo("rue Nationale");
        assertThat(payload.getNumber()).isEqualTo("12");
        assertThat(payload.getComplement()).isEqualTo("Bât. B");
        assertThat(payload.getCityId()).isEqualTo(cityId);
        assertThat(payload.getCity()).isEqualTo("Lille");
        assertThat(payload.getLatitude()).isEqualTo(50.63);
        assertThat(payload.getLongitude()).isEqualTo(3.06);
    }

    @Test
    void testToAddressPayloadWithoutCityShouldLeaveCityFieldsNull() {
        AddressPayload payload = mapper.toAddressPayload(AddressModel.builder().road("rue Nationale").build());

        assertThat(payload.getCityId()).isNull();
        assertThat(payload.getCity()).isNull();
    }

    @Test
    void testToAddressPayloadShouldReturnNullForNullModel() {
        assertThat(mapper.toAddressPayload(null)).isNull();
    }
}
