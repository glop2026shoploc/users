package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.address.CityModel;
import com.glop.users.out.jpadata.entity.CityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CityMapper {
    @Mapping(target = "id", source = "cityId")
    @Mapping(target = "name", source= "name")
    @Mapping(target = "country", ignore = true)
    CityModel toCityModel(CityEntity cityEntity);
}
