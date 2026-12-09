package com.glop.users.out.jpadata.mapper;

import com.glop.users.domain.model.EmployeeModel;
import com.glop.users.out.jpadata.entity.EmployeeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EmployeeOutMapper {

    @Mapping(target = "shopAddress", ignore = true)
    @Mapping(target = "employeeId", source = "employeeId")
    @Mapping(target = "shopId", source = "shopId")
    @Mapping(target = "role", source = "role")
    EmployeeModel toEmployeeModel(EmployeeEntity employeeEntity);
}
