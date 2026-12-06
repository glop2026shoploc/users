package com.glop.users.out.catalogue.payload.response;

import java.util.List;
import java.util.UUID;

/** POST {catalogue}/shops. */
public record CatalogueShopResponse(UUID shopId, String name, String siret, List<UUID> categoryIds,
                             Address address, String status) {
    public record Address(UUID addressId, String road, String number, String complement, UUID cityId, Double latitude, Double longitude) {
    }
}
