package com.glop.users.out.catalogue.mapper;

import com.glop.users.domain.model.ShopkeeperModel;
import com.glop.users.domain.model.ShopkeeperStatus;
import com.glop.users.domain.model.address.AddressModel;
import com.glop.users.out.catalogue.payload.response.CatalogueShopResponse;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CatalogueShopMapperTest {
    private static final UUID SHOP_ID = UUID.randomUUID();
    private static final UUID CITY_ID = UUID.randomUUID();
    private static final UUID ADDRESS_ID = UUID.randomUUID();
    private static final UUID FIRST_CATEGORY = UUID.randomUUID();
    private static final UUID SECOND_CATEGORY = UUID.randomUUID();

    private final CatalogueShopMapper mapper = new CatalogueShopMapperImpl();

    private static CatalogueShopResponse.Address address() {
        return new CatalogueShopResponse.Address(ADDRESS_ID, "rue Nationale", "3", "2e étage", CITY_ID, 50.63, 3.06);
    }

    @Test
    void testToModelShouldMapEveryField() {
        CatalogueShopResponse response = new CatalogueShopResponse(SHOP_ID, "MonCommerce", "12345678900013",
                List.of(FIRST_CATEGORY, SECOND_CATEGORY), address(), "VALIDATED");

        ShopkeeperModel model = mapper.toModel(response);

        assertThat(model.getShopId()).isEqualTo(SHOP_ID);
        assertThat(model.getCompanyName()).isEqualTo("MonCommerce");
        assertThat(model.getSiret()).isEqualTo("12345678900013");
        assertThat(model.getCategoryId()).isEqualTo(FIRST_CATEGORY);
        assertThat(model.getStatus()).isEqualTo(ShopkeeperStatus.VALIDATED);
        assertThat(model.getOwner()).isNull();
        assertThat(model.getAddress().getId()).isEqualTo(ADDRESS_ID);
    }

    @Test
    void testToModelShouldReturnNullForNullResponse() {
        assertThat(mapper.toModel(null)).isNull();
    }

    @Test
    void testToAddressShouldMapEveryField() {
        AddressModel model = mapper.toAddress(address());

        assertThat(model.getId()).isEqualTo(ADDRESS_ID);
        assertThat(model.getRoad()).isEqualTo("rue Nationale");
        assertThat(model.getNumber()).isEqualTo("3");
        assertThat(model.getComplement()).isEqualTo("2e étage");
        assertThat(model.getCityModel().getId()).isEqualTo(CITY_ID);
        assertThat(model.getLatitude()).isEqualTo(50.63);
        assertThat(model.getLongitude()).isEqualTo(3.06);
    }

    @Test
    void testToAddressShouldReturnNullForNullAddress() {
        assertThat(mapper.toAddress(null)).isNull();
    }

    @Test
    void testToCategoryShouldKeepFirstOrNull() {
        assertThat(mapper.toCategory(List.of(FIRST_CATEGORY, SECOND_CATEGORY))).isEqualTo(FIRST_CATEGORY);
        assertThat(mapper.toCategory(List.of())).isNull();
        assertThat(mapper.toCategory(null)).isNull();
    }

    @Test
    void testToStatusShouldDefaultToWaiting() {
        assertThat(mapper.toStatus(null)).isEqualTo(ShopkeeperStatus.WAITING);
        assertThat(mapper.toStatus("WAITING")).isEqualTo(ShopkeeperStatus.WAITING);
        assertThat(mapper.toStatus("VALIDATED")).isEqualTo(ShopkeeperStatus.VALIDATED);
    }

    @Test
    void testToStatusShouldRejectUnknownValue() {
        assertThatThrownBy(() -> mapper.toStatus("UNKNOWN")).isInstanceOf(IllegalArgumentException.class);
    }
}
