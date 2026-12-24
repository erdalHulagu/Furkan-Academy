
package com.furkanacademy.identity.repository;

import com.furkanacademy.identity.entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserSessionRepository extends JpaRepository<UserSession, UUID> {

    List<UserSession> findAllByUserIdAndRevokedAtIsNull(UUID userId);

    List<UserSession> findAllByUserId(UUID userId);
}
