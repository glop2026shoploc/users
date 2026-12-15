package com.glop.users.out.catalogue.mapper;

import com.glop.users.domain.model.ShopkeeperModel;
import com.glop.users.domain.model.ShopkeeperStatus;
import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.address.AddressModel;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.out.catalogue.payload.response.CatalogueShopResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public abstract class CatalogueShopMapper {

    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "shopId", source = "shopId")
    @Mapping(target = "companyName", source = "name")
    @Mapping(target = "siret", source = "siret")
    @Mapping(target = "categoryId", source = "categoryIds" , qualifiedByName ="toCategory")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "status", source = "status" ,qualifiedByName = "toStatus")
    public abstract ShopkeeperModel toModel(CatalogueShopResponse response);

    @Mapping(target = "id", source = "addressId")
    @Mapping(target = "cityModel.id",source = "cityId")
    @Mapping(target = "road", source = "road")
    @Mapping(target = "number", source = "number")
    @Mapping(target = "complement", source = "complement")
    @Mapping(target = "latitude", source = "latitude")
    @Mapping(target = "longitude", source = "longitude")
    public abstract AddressModel toAddress(CatalogueShopResponse.Address address);


    @Named("toCategory")
    public UUID toCategory(List<UUID> categoryIds){
        if(categoryIds==null || categoryIds.isEmpty())return null;
        return categoryIds.getFirst();
    }

    @Named("toStatus")
    public ShopkeeperStatus toStatus(String status){
        if(status==null)return ShopkeeperStatus.WAITING;
        return ShopkeeperStatus.valueOf(status);
    }
}
