package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.UserModel;
import com.glop.users.out.jpadata.entity.AdminEntity;
import com.glop.users.out.jpadata.entity.ClientEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/** Profils client / admin, avec le nom de la ville (via {@link ReferentialOutMapper}). */
@Mapper(componentModel = "spring", uses = ReferentialOutMapper.class, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProfileOutMapper {

    @Mapping(target = "clientId", source = "clientId")
    @Mapping(target = "cityModel", source = "city")
    UserModel.UserClientModel toUserClientModel(ClientEntity clientEntity);

    @Mapping(target = "adminId", source = "adminId")
    @Mapping(target = "cityModel", source = "city")
    UserModel.UserAdminModel toUserAdminModel(AdminEntity adminEntity);
}
