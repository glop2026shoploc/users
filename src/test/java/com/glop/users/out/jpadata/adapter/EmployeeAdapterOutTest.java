package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.out.jpadata.entity.EmployeeEntity;
import com.glop.users.out.jpadata.mapper.EmployeeOutMapper;
import com.glop.users.out.jpadata.repository.EmployeeRepository;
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
class EmployeeAdapterOutTest {
    private static final UUID USER_ID = UUID.randomUUID();

    @Mock
    private EmployeeRepository employeeRepository;
    @Mock
    private EmployeeOutMapper employeeOutMapper;
    @InjectMocks
    private EmployeeAdapterOut adapter;

    @Test
    void testFindEmployeeByUserIdShouldMapEmployeeWhenFound() {
        EmployeeEntity entity = new EmployeeEntity();
        EmployeeModel expected = EmployeeModel.builder().shopId(UUID.randomUUID()).build();
        when(employeeRepository.findOptionalByUser_UserId(USER_ID)).thenReturn(Optional.of(entity));
        when(employeeOutMapper.toEmployeeModel(entity)).thenReturn(expected);

        assertThat(adapter.findEmployeeByUserId(USER_ID)).contains(expected);
    }

    @Test
    void testFindEmployeeByUserIdShouldReturnEmptyWhenNotMerchant() {
        when(employeeRepository.findOptionalByUser_UserId(USER_ID)).thenReturn(Optional.empty());

        assertThat(adapter.findEmployeeByUserId(USER_ID)).isEmpty();
        verify(employeeOutMapper, never()).toEmployeeModel(any());
    }
}
