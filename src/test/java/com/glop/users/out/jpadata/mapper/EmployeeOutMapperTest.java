package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.domain.model.EmployeeRole;
import com.glop.users.out.jpadata.entity.EmployeeEntity;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class EmployeeOutMapperTest {
    private final EmployeeOutMapper mapper = new EmployeeOutMapperImpl();

    private static EmployeeEntity employee(com.glop.users.out.jpadata.entity.EmployeeRole role) {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setEmployeeId(UUID.randomUUID());
        employee.setShopId(UUID.randomUUID());
        employee.setRole(role);
        return employee;
    }

    @Test
    void testToEmployeeModelShouldMapOwner() {
        EmployeeEntity entity = employee(com.glop.users.out.jpadata.entity.EmployeeRole.OWNER);

        EmployeeModel model = mapper.toEmployeeModel(entity);

        assertThat(model.getEmployeeId()).isEqualTo(entity.getEmployeeId());
        assertThat(model.getShopId()).isEqualTo(entity.getShopId());
        assertThat(model.getRole()).isEqualTo(EmployeeRole.OWNER);
    }

    @Test
    void testToEmployeeModelShouldMapEmployee() {
        assertThat(mapper.toEmployeeModel(employee(com.glop.users.out.jpadata.entity.EmployeeRole.EMPLOYEE)).getRole())
                .isEqualTo(EmployeeRole.EMPLOYEE);
    }

    @Test
    void testToEmployeeModelWithoutRoleShouldMapNullRole() {
        assertThat(mapper.toEmployeeModel(employee(null)).getRole()).isNull();
    }

    @Test
    void testToEmployeeModelShouldReturnNullForNullEntity() {
        assertThat(mapper.toEmployeeModel(null)).isNull();
    }
}
