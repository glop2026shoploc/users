package com.glop.users.in.restapi.mapper;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.EmployeeRole;
import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.UserRole;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.in.restapi.payload.user.AdminInfoPayload;
import com.glop.users.in.restapi.payload.user.ClientInfoPayload;
import com.glop.users.in.restapi.payload.user.MerchantInfoPayload;
import com.glop.users.in.restapi.payload.user.UserInfoPayload;
import com.glop.users.in.restapi.payload.user.UserRoleEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {
    private static final UUID USER_ID = UUID.randomUUID();
    private static final UUID CITY_ID = UUID.randomUUID();
    private static final UUID SHOP_ID = UUID.randomUUID();

    private UserMapper mapper;

    @BeforeEach
    void setUp() {
        UserMapperImpl impl = new UserMapperImpl();
        ReflectionTestUtils.setField(impl, "addressMapper", new AddressMapperImpl());
        mapper = impl;
    }

    private static CityModel lille() {
        return CityModel.builder().id(CITY_ID).name("Lille").build();
    }

    private static UserModel baseUser() throws Exception {
        UserModel user = new UserModel();
        user.setUserId(USER_ID);
        user.setEmail("jean.dupont@glop.fr");
        user.setFirstName("Jean");
        user.setLastName("Dupont");
        user.setPassword("secret-password");
        user.setEncodedPassword("encoded");
        user.setUserImageUrl(URI.create("https://randomuser.me/api/portraits/med/men/1.jpg").toURL());
        return user;
    }

    @Test
    void testToUserInfoShouldMapIdentityAndEveryRoleBlock() throws Exception {
        UserModel user = baseUser();
        user.setRoles(List.of(UserRole.CLIENT, UserRole.MERCHANT, UserRole.ADMIN));
        user.setUserClientModel(UserModel.UserClientModel.builder().clientId(UUID.randomUUID()).cityModel(lille()).build());
        user.setUserAdminModel(UserModel.UserAdminModel.builder().adminId(UUID.randomUUID()).cityModel(lille()).build());
        user.setUserMerchantModel(EmployeeModel.builder().employeeId(UUID.randomUUID()).shopId(SHOP_ID).role(EmployeeRole.OWNER).build());

        UserInfoPayload payload = mapper.toUserInfo(user);

        assertThat(payload.getUserId()).isEqualTo(USER_ID);
        assertThat(payload.getEmail()).isEqualTo("jean.dupont@glop.fr");
        assertThat(payload.getFirstName()).isEqualTo("Jean");
        assertThat(payload.getLastName()).isEqualTo("Dupont");
        assertThat(payload.getUserImageUrl()).isEqualTo(user.getUserImageUrl());
        assertThat(payload.getRoles()).containsExactly(UserRoleEnum.CLIENT, UserRoleEnum.MERCHANT, UserRoleEnum.ADMIN);
        assertThat(payload.getClientInfo().getCityId()).isEqualTo(CITY_ID);
        assertThat(payload.getClientInfo().getCityName()).isEqualTo("Lille");
        assertThat(payload.getAdminInfo().getCityId()).isEqualTo(CITY_ID);
        assertThat(payload.getAdminInfo().getCityName()).isEqualTo("Lille");
        assertThat(payload.getMerchantInfo().getShopId()).isEqualTo(SHOP_ID);
        assertThat(payload.getMerchantInfo().getEmployeeRole()).isEqualTo("OWNER");
    }

    @Test
    void testToUserInfoWithoutRoleShouldLeaveRoleBlocksNull() throws Exception {
        UserModel user = baseUser();
        user.setUserImageUrl(null);
        user.setRoles(List.of());

        UserInfoPayload payload = mapper.toUserInfo(user);

        assertThat(payload.getRoles()).isEmpty();
        assertThat(payload.getUserImageUrl()).isNull();
        assertThat(payload.getClientInfo()).isNull();
        assertThat(payload.getMerchantInfo()).isNull();
        assertThat(payload.getAdminInfo()).isNull();
    }

    @Test
    void testToUserInfoShouldReturnNullForNullModel() {
        assertThat(mapper.toUserInfo(null)).isNull();
    }

    @Test
    void testToClientInfoWithoutCityShouldMapNullCity() {
        ClientInfoPayload payload = mapper.toClientInfo(UserModel.UserClientModel.builder().clientId(UUID.randomUUID()).build());

        assertThat(payload.getCityId()).isNull();
        assertThat(payload.getCityName()).isNull();
    }

    @Test
    void testToAdminInfoWithoutCityShouldMapNullCity() {
        AdminInfoPayload payload = mapper.toAdminInfo(UserModel.UserAdminModel.builder().adminId(UUID.randomUUID()).build());

        assertThat(payload.getCityId()).isNull();
        assertThat(payload.getCityName()).isNull();
    }

    @Test
    void testToMerchantInfoShouldMapEmployeeRole() {
        MerchantInfoPayload payload = mapper.toMerchantInfo(
                EmployeeModel.builder().shopId(SHOP_ID).role(EmployeeRole.EMPLOYEE).build());

        assertThat(payload.getShopId()).isEqualTo(SHOP_ID);
        assertThat(payload.getEmployeeRole()).isEqualTo("EMPLOYEE");
    }

    @Test
    void testToMerchantInfoWithoutRoleShouldMapNullRole() {
        assertThat(mapper.toMerchantInfo(EmployeeModel.builder().shopId(SHOP_ID).build()).getEmployeeRole()).isNull();
    }
}
