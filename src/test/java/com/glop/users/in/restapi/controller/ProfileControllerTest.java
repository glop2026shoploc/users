package com.glop.users.in.restapi.controller;

import com.glop.users.config.security.CustomUserDetails;
import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.EmployeeRole;
import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.UserRole;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.domain.port.in.ProfilePortIn;
import com.glop.users.in.restapi.mapper.AddressMapperImpl;
import com.glop.users.in.restapi.mapper.UserMapperImpl;
import com.glop.users.in.restapi.payload.user.UserInfoPayload;
import com.glop.users.in.restapi.payload.user.UserRoleEnum;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProfileControllerTest {
    private static final UUID USER_ID = UUID.randomUUID();
    private static final UUID CITY_ID = UUID.randomUUID();
    private static final UUID SHOP_ID = UUID.randomUUID();

    @Mock
    private ProfilePortIn profilePortIn;

    @Test
    void testGetMyProfileShouldMapRolesAndRoleBlocks() {
        UserModel user = new UserModel();
        user.setUserId(USER_ID);
        user.setFirstName("Jean");
        user.setEmail("jean@glop.fr");
        user.setRoles(List.of(UserRole.CLIENT, UserRole.MERCHANT));
        user.setUserClientModel(new UserModel.UserClientModel(UUID.randomUUID(),
                CityModel.builder().id(CITY_ID).name("Lille").build()));
        user.setUserMerchantModel(EmployeeModel.builder().employeeId(UUID.randomUUID()).shopId(SHOP_ID).role(EmployeeRole.OWNER).build());
        when(profilePortIn.getUserInformation(USER_ID)).thenReturn(user);
        CustomUserDetails me = CustomUserDetails.builder().userId(USER_ID).email("jean@glop.fr").authorities(List.of()).build();

        UserMapperImpl userMapper = new UserMapperImpl();
        ReflectionTestUtils.setField(userMapper, "addressMapper", new AddressMapperImpl());

        UserInfoPayload payload = new ProfileController(profilePortIn, userMapper).getMyProfile(me);

        assertThat(payload.getUserId()).isEqualTo(USER_ID);
        assertThat(payload.getFirstName()).isEqualTo("Jean");
        assertThat(payload.getRoles()).containsExactly(UserRoleEnum.CLIENT, UserRoleEnum.MERCHANT);
        assertThat(payload.getClientInfo().getCityId()).isEqualTo(CITY_ID);
        assertThat(payload.getClientInfo().getCityName()).isEqualTo("Lille");
        assertThat(payload.getMerchantInfo().getShopId()).isEqualTo(SHOP_ID);
        assertThat(payload.getMerchantInfo().getEmployeeRole()).isEqualTo("OWNER");
        assertThat(payload.getAdminInfo()).isNull();
    }
}
