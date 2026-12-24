
package com.furkanacademy.identity.entity;

import com.furkanacademy.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PROTECTED;

@Getter
@Entity
@Table(
    name = "user_sessions",
    indexes = {
        @Index(name = "idx_user_session_user", columnList = "user_id"),
        @Index(name = "idx_user_session_expires", columnList = "expires_at")
    }
)
@NoArgsConstructor(access = PROTECTED)
public class UserSession extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "device_name", length = 150)
    private String deviceName;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", length = 500)
    private String userAgent;

    @Column(name = "last_activity_at", nullable = false)
    private Instant lastActivityAt;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

    @Version
    private Long version;

    private UserSession(
            UUID userId,
            String deviceName,
            String ipAddress,
            String userAgent,
            Instant expiresAt
    ) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        if (expiresAt == null || !expiresAt.isAfter(Instant.now())) {
            throw new IllegalArgumentException(
                "Expiration must be in the future"
            );
        }

        this.userId = userId;
        this.deviceName = deviceName;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.lastActivityAt = Instant.now();
        this.expiresAt = expiresAt;
    }

    public static UserSession create(
            UUID userId,
            String deviceName,
            String ipAddress,
            String userAgent,
            Instant expiresAt
    ) {
        return new UserSession(
            userId,
            deviceName,
            ipAddress,
            userAgent,
            expiresAt
        );
    }

    public void updateActivity() {
        if (isActive()) {
            this.lastActivityAt = Instant.now();
        }
    }

    public void revoke() {
        if (this.revokedAt == null) {
            this.revokedAt = Instant.now();
        }
    }

    public boolean isRevoked() {
        return this.revokedAt != null;
    }

    public boolean isExpired() {
        return !this.expiresAt.isAfter(Instant.now());
    }

    public boolean isActive() {
        return !isRevoked() && !isExpired();
    }
}
