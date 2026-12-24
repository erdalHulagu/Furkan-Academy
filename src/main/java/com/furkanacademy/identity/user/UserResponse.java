
package com.furkanacademy.identity.user;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(

        UUID id,
        String email,
        boolean enabled,
        boolean emailVerified,
        Instant createdAt

) {}
