package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.port.out.EmployeePortOut;
import com.glop.users.out.jpadata.mapper.EmployeeOutMapper;
import com.glop.users.out.jpadata.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class EmployeeAdapterOut implements EmployeePortOut {
    private final EmployeeRepository employeeRepository;
    private final EmployeeOutMapper employeeOutMapper;

    @Override
    public Optional<EmployeeModel> findEmployeeByUserId(UUID userId) {
        return employeeRepository.findOptionalByUser_UserId(userId).map(employeeOutMapper::toEmployeeModel);
    }
}
