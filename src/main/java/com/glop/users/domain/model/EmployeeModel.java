package com.glop.users.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/** Rattachement d'un utilisateur à un magasin (géré par catalogue). */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeModel {
    private UUID employeeId;
    private UUID shopId;
    private EmployeeRole role;
}
