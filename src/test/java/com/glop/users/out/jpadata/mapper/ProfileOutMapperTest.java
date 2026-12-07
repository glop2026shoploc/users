package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.UserModel;
import com.glop.users.out.jpadata.entity.AdminEntity;
import com.glop.users.out.jpadata.entity.CityEntity;
import com.glop.users.out.jpadata.entity.ClientEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ProfileOutMapperTest {
    private final ProfileOutMapper mapper = new ProfileOutMapperImpl();

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(mapper, "referentialOutMapper", new ReferentialOutMapperImpl());
    }

    private static CityEntity lille() {
        CityEntity city = new CityEntity();
        city.setCityId(UUID.randomUUID());
        city.setName("Lille");
        city.setZipCode("59000");
        return city;
    }

    @Test
    void testToUserClientModelShouldMapClientIdAndCity() {
        ClientEntity client = new ClientEntity();
        client.setClientId(UUID.randomUUID());
        client.setCity(lille());

        UserModel.UserClientModel model = mapper.toUserClientModel(client);

        assertThat(model.getClientId()).isEqualTo(client.getClientId());
        assertThat(model.getCityModel().getId()).isEqualTo(client.getCity().getCityId());
        assertThat(model.getCityModel().getName()).isEqualTo("Lille");
        assertThat(model.getCityModel().getCountry()).isNull();
    }

    @Test
    void testToUserAdminModelShouldMapAdminIdAndCity() {
        AdminEntity admin = new AdminEntity();
        admin.setAdminId(UUID.randomUUID());
        admin.setCity(lille());

        UserModel.UserAdminModel model = mapper.toUserAdminModel(admin);

        assertThat(model.getAdminId()).isEqualTo(admin.getAdminId());
        assertThat(model.getCityModel().getId()).isEqualTo(admin.getCity().getCityId());
        assertThat(model.getCityModel().getName()).isEqualTo("Lille");
    }

    @Test
    void testWithoutCityShouldMapNullCityModel() {
        ClientEntity client = new ClientEntity();
        client.setClientId(UUID.randomUUID());
        AdminEntity admin = new AdminEntity();
        admin.setAdminId(UUID.randomUUID());

        assertThat(mapper.toUserClientModel(client).getCityModel()).isNull();
        assertThat(mapper.toUserAdminModel(admin).getCityModel()).isNull();
    }

    @Test
    void testNullEntitiesShouldReturnNull() {
        assertThat(mapper.toUserClientModel(null)).isNull();
        assertThat(mapper.toUserAdminModel(null)).isNull();
    }
}
