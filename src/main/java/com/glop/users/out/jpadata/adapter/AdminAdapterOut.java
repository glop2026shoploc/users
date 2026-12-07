package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.UserModel;
import com.glop.users.domain.port.out.AdminPortOut;
import com.glop.users.out.jpadata.mapper.ProfileOutMapper;
import com.glop.users.out.jpadata.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AdminAdapterOut implements AdminPortOut {
    private final AdminRepository adminRepository;
    private final ProfileOutMapper profileOutMapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<UserModel.UserAdminModel> findAdminByUserId(UUID userId) {
        return adminRepository.findOptionalByUser_UserId(userId).map(profileOutMapper::toUserAdminModel);
    }
}
