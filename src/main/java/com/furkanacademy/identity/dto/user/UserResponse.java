
package com.furkanacademy.identity.dto.user;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(

        UUID id,
        String email,
        boolean enabled,
        boolean emailVerified,
        Instant createdAt

) {}
