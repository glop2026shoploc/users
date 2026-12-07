package com.glop.users.out.catalogue.payload.request;

import java.util.List;
import java.util.UUID;

/** POST {catalogue}/shops. */
public record CatalogueShopRequest(String name, String siret, List<UUID> categoryIds, Address address) {
    public record Address(String road, String number, String complement, UUID cityId, Double latitude, Double longitude) {
    }
}
