package com.glop.users.domain.service;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.EmployeeRole;
import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.UserRole;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.domain.model.ShopkeeperModel;
import com.glop.users.domain.model.address.AddressModel;
import com.glop.users.domain.port.out.AdminPortOut;
import com.glop.users.domain.port.out.CityPortOut;
import com.glop.users.domain.port.out.ClientPortOut;
import com.glop.users.domain.port.out.EmployeePortOut;
import com.glop.users.domain.port.out.ShopPortOut;
import com.glop.users.domain.port.out.UserImagePortOut;
import com.glop.users.domain.port.out.UserPortOut;
import com.glop.users.exception.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.URL;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserProfileServiceTest {
    private static final UUID USER_ID = UUID.randomUUID();

    @Mock
    private UserPortOut userPortOut;
    @Mock
    private UserImagePortOut userImagePortOut;
    @Mock
    private ClientPortOut clientPortOut;
    @Mock
    private EmployeePortOut employeePortOut;
    @Mock
    private AdminPortOut adminPortOut;
    @Mock
    private ShopPortOut shopPortOut;
    @Mock
    private CityPortOut cityPortOut;
    @InjectMocks
    private UserProfileService service;

    private static UserModel user() {
        UserModel user = new UserModel();
        user.setUserId(USER_ID);
        user.setEmail("user@glop.fr");
        return user;
    }

    @Test
    void testGetUserInformationShouldThrowWhenUserIsUnknown() {
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getUserInformation(USER_ID)).isInstanceOf(UserNotFoundException.class);
    }

    @Test
    void testGetUserInformationShouldFillClientProfileAndImage() throws Exception {
        URL image = URI.create("https://randomuser.me/api/portraits/med/men/1.jpg").toURL();
        UserModel.UserClientModel client = new UserModel.UserClientModel(UUID.randomUUID(),
                CityModel.builder().id(UUID.randomUUID()).name("Lille").build());
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.of(user()));
        when(userImagePortOut.getUserImageUrl(USER_ID)).thenReturn(image);
        when(clientPortOut.findUserClientByUserId(USER_ID)).thenReturn(Optional.of(client));
        when(employeePortOut.findEmployeeByUserId(USER_ID)).thenReturn(Optional.empty());
        when(adminPortOut.findAdminByUserId(USER_ID)).thenReturn(Optional.empty());

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getRoles()).containsExactly(UserRole.CLIENT);
        assertThat(profile.getUserClientModel()).isEqualTo(client);
        assertThat(profile.getUserMerchantModel()).isNull();
        assertThat(profile.getUserAdminModel()).isNull();
        assertThat(profile.getUserImageUrl()).isEqualTo(image);
    }

    @Test
    void testGetUserInformationShouldCombineSeveralRoles() {
        EmployeeModel employee = EmployeeModel.builder().employeeId(UUID.randomUUID()).shopId(UUID.randomUUID()).role(EmployeeRole.OWNER).build();
        UserModel.UserAdminModel admin = new UserModel.UserAdminModel(UUID.randomUUID(), new CityModel());
        UUID cityId = UUID.randomUUID();
        CityModel lille = CityModel.builder().id(cityId).name("Lille").build();
        ShopkeeperModel shop = new ShopkeeperModel();
        shop.setShopId(employee.getShopId());
        shop.setAddress(AddressModel.builder().road("rue Nationale")
                .cityModel(CityModel.builder().id(cityId).build()).build());
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.of(user()));
        when(userImagePortOut.getUserImageUrl(USER_ID)).thenReturn(null);
        when(clientPortOut.findUserClientByUserId(USER_ID)).thenReturn(Optional.empty());
        when(employeePortOut.findEmployeeByUserId(USER_ID)).thenReturn(Optional.of(employee));
        when(shopPortOut.findById(employee.getShopId())).thenReturn(Optional.of(shop));
        when(cityPortOut.findById(cityId)).thenReturn(Optional.of(lille));
        when(adminPortOut.findAdminByUserId(USER_ID)).thenReturn(Optional.of(admin));

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getRoles()).containsExactly(UserRole.MERCHANT, UserRole.ADMIN);
        assertThat(profile.getUserMerchantModel()).isEqualTo(employee);
        assertThat(profile.getUserMerchantModel().getShopAddress().getRoad()).isEqualTo("rue Nationale");
        assertThat(profile.getUserMerchantModel().getShopAddress().getCityModel()).isEqualTo(lille);
        assertThat(profile.getUserAdminModel()).isEqualTo(admin);
        assertThat(profile.getUserImageUrl()).isNull();
    }

    private EmployeeModel givenUserIsOnlyMerchant() {
        EmployeeModel employee = EmployeeModel.builder().employeeId(UUID.randomUUID()).shopId(UUID.randomUUID()).role(EmployeeRole.EMPLOYEE).build();
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.of(user()));
        when(clientPortOut.findUserClientByUserId(USER_ID)).thenReturn(Optional.empty());
        when(employeePortOut.findEmployeeByUserId(USER_ID)).thenReturn(Optional.of(employee));
        when(adminPortOut.findAdminByUserId(USER_ID)).thenReturn(Optional.empty());
        return employee;
    }

    @Test
    void testGetUserInformationShouldKeepMerchantRoleWhenShopIsUnknown() {
        EmployeeModel employee = givenUserIsOnlyMerchant();
        when(shopPortOut.findById(employee.getShopId())).thenReturn(Optional.empty());

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getRoles()).containsExactly(UserRole.MERCHANT);
        assertThat(profile.getUserMerchantModel().getShopAddress()).isNull();
        verifyNoInteractions(cityPortOut);
    }

    @Test
    void testGetUserInformationShouldLeaveCityNullWhenCityIsUnknown() {
        EmployeeModel employee = givenUserIsOnlyMerchant();
        UUID cityId = UUID.randomUUID();
        ShopkeeperModel shop = new ShopkeeperModel();
        shop.setAddress(AddressModel.builder().road("rue Nationale")
                .cityModel(CityModel.builder().id(cityId).build()).build());
        when(shopPortOut.findById(employee.getShopId())).thenReturn(Optional.of(shop));
        when(cityPortOut.findById(cityId)).thenReturn(Optional.empty());

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getUserMerchantModel().getShopAddress().getRoad()).isEqualTo("rue Nationale");
        assertThat(profile.getUserMerchantModel().getShopAddress().getCityModel()).isNull();
    }

    @Test
    void testGetUserInformationWithoutAnyRoleShouldReturnEmptyRoles() {
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.of(user()));
        when(clientPortOut.findUserClientByUserId(USER_ID)).thenReturn(Optional.empty());
        when(employeePortOut.findEmployeeByUserId(USER_ID)).thenReturn(Optional.empty());
        when(adminPortOut.findAdminByUserId(USER_ID)).thenReturn(Optional.empty());

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getRoles()).isEmpty();
        verifyNoInteractions(shopPortOut, cityPortOut);
    }
}
