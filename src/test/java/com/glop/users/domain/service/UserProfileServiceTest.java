package com.glop.users.domain.service;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.EmployeeRole;
import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.UserRole;
import com.glop.users.domain.model.address.CityModel;
import com.glop.users.domain.port.out.AdminPortOut;
import com.glop.users.domain.port.out.ClientPortOut;
import com.glop.users.domain.port.out.EmployeePortOut;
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
        EmployeeModel employee = new EmployeeModel(UUID.randomUUID(), UUID.randomUUID(), EmployeeRole.OWNER);
        UserModel.UserAdminModel admin = new UserModel.UserAdminModel(UUID.randomUUID(), new CityModel());
        when(userPortOut.findById(USER_ID)).thenReturn(Optional.of(user()));
        when(userImagePortOut.getUserImageUrl(USER_ID)).thenReturn(null);
        when(clientPortOut.findUserClientByUserId(USER_ID)).thenReturn(Optional.empty());
        when(employeePortOut.findEmployeeByUserId(USER_ID)).thenReturn(Optional.of(employee));
        when(adminPortOut.findAdminByUserId(USER_ID)).thenReturn(Optional.of(admin));

        UserModel profile = service.getUserInformation(USER_ID);

        assertThat(profile.getRoles()).containsExactly(UserRole.MERCHANT, UserRole.ADMIN);
        assertThat(profile.getUserMerchantModel()).isEqualTo(employee);
        assertThat(profile.getUserAdminModel()).isEqualTo(admin);
        assertThat(profile.getUserImageUrl()).isNull();
    }
}
