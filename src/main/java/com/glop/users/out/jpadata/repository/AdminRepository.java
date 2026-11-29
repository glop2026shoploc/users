package com.glop.users.out.jpadata.repository;

import com.glop.users.out.jpadata.entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AdminRepository extends JpaRepository<AdminEntity, UUID> {
    Optional<AdminEntity> findOptionalByUser_UserId(UUID userId);
}
