
package com.furkanacademy.identity.repository;

import com.furkanacademy.identity.entity.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RolePermissionRepository extends JpaRepository<RolePermission, UUID> {

    List<RolePermission> findAllByRoleIdAndEnabledTrue(UUID roleId);

    Optional<RolePermission> findByRoleIdAndPermissionId(
            UUID roleId,
            UUID permissionId
    );

    boolean existsByRoleIdAndPermissionIdAndEnabledTrue(
            UUID roleId,
            UUID permissionId
    );
}
