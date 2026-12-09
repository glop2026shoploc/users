package com.glop.users.domain.service;

import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.model.UserRole;
import com.glop.users.domain.model.address.AddressModel;
import com.glop.users.domain.port.in.ProfilePortIn;
import com.glop.users.domain.port.out.*;
import com.glop.users.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserProfileService implements ProfilePortIn {
    private final UserPortOut userPortOut;
    private final UserImagePortOut userImagePortOut;
    private final ClientPortOut clientPortOut;
    private final EmployeePortOut employeePortOut;
    private final AdminPortOut adminPortOut;
    private final ShopPortOut shopPortOut;
    private final CityPortOut cityPortOut;

    @Override
    public UserModel getUserInformation(UUID userId) {
        UserModel userModel = userPortOut.findById(userId).orElseThrow(UserNotFoundException::new);
        userModel.setUserImageUrl(userImagePortOut.getUserImageUrl(userId));
        List<UserRole> roles = new ArrayList<>();
        clientPortOut.findUserClientByUserId(userId).ifPresent(client -> {
            roles.add(UserRole.CLIENT);
            userModel.setUserClientModel(client);
        });
        employeePortOut.findEmployeeByUserId(userId).ifPresent(employee -> {
            shopPortOut.findById(employee.getShopId())
                    .ifPresent(shop->{
                            AddressModel address = shop.getAddress();
                            address.setCityModel(cityPortOut.findById(address.getCityModel().getId()).orElse(null));
                            employee.setShopAddress(address);
                    });
            roles.add(UserRole.MERCHANT);
            userModel.setUserMerchantModel(employee);

        });
        adminPortOut.findAdminByUserId(userId).ifPresent(admin -> {
            roles.add(UserRole.ADMIN);
            userModel.setUserAdminModel(admin);
        });
        userModel.setRoles(roles);
        return userModel;
    }
}
