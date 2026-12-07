package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.UserModel;
import com.glop.users.out.jpadata.entity.AdminEntity;
import com.glop.users.out.jpadata.mapper.ProfileOutMapper;
import com.glop.users.out.jpadata.repository.AdminRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdminAdapterOutTest {
    private static final UUID USER_ID = UUID.randomUUID();

    @Mock
    private AdminRepository adminRepository;
    @Mock
    private ProfileOutMapper profileOutMapper;
    @InjectMocks
    private AdminAdapterOut adapter;

    @Test
    void testFindAdminByUserIdShouldMapAdminWhenFound() {
        AdminEntity entity = new AdminEntity();
        UserModel.UserAdminModel expected = UserModel.UserAdminModel.builder().adminId(UUID.randomUUID()).build();
        when(adminRepository.findOptionalByUser_UserId(USER_ID)).thenReturn(Optional.of(entity));
        when(profileOutMapper.toUserAdminModel(entity)).thenReturn(expected);

        assertThat(adapter.findAdminByUserId(USER_ID)).contains(expected);
    }

    @Test
    void testFindAdminByUserIdShouldReturnEmptyWhenNotAdmin() {
        when(adminRepository.findOptionalByUser_UserId(USER_ID)).thenReturn(Optional.empty());

        assertThat(adapter.findAdminByUserId(USER_ID)).isEmpty();
        verify(profileOutMapper, never()).toUserAdminModel(any());
    }
}
