package com.glop.users.in.restapi.mapper;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.UserModel;
import com.glop.users.in.restapi.payload.user.AdminInfoPayload;
import com.glop.users.in.restapi.payload.user.ClientInfoPayload;
import com.glop.users.in.restapi.payload.user.MerchantInfoPayload;
import com.glop.users.in.restapi.payload.user.UserInfoPayload;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR, uses = {AddressMapper.class})
public interface UserMapper {

    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "userImageUrl", source = "userImageUrl")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "roles", source = "roles")
    @Mapping(target = "clientInfo", source = "userClientModel")
    @Mapping(target = "merchantInfo", source = "userMerchantModel")
    @Mapping(target = "adminInfo", source = "userAdminModel")
    UserInfoPayload toUserInfo(UserModel userModel);

    @Mapping(target = "cityId", source = "cityModel.id")
    @Mapping(target = "cityName", source = "cityModel.name")
    ClientInfoPayload toClientInfo(UserModel.UserClientModel clientModel);

    @Mapping(target = "cityId", source = "cityModel.id")
    @Mapping(target = "cityName", source = "cityModel.name")
    AdminInfoPayload toAdminInfo(UserModel.UserAdminModel adminModel);

    @Mapping(target = "addressPayload", source = "shopAddress")
    @Mapping(target = "shopId", source = "shopId")
    @Mapping(target = "employeeRole", source = "role")
    MerchantInfoPayload toMerchantInfo(EmployeeModel employeeModel);
}
