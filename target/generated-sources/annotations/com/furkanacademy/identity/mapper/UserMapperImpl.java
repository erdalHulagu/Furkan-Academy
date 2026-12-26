package com.furkanacademy.identity.mapper;

import com.furkanacademy.identity.dto.user.UserResponse;
import com.furkanacademy.identity.entity.User;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-26T21:22:04+0000",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.35.0.v20230814-2020, environment: Java 17.0.8.1 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserResponse toResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UUID id = null;
        String email = null;
        boolean enabled = false;
        boolean emailVerified = false;
        Instant createdAt = null;

        id = user.getId();
        email = user.getEmail();
        enabled = user.isEnabled();
        emailVerified = user.isEmailVerified();
        createdAt = user.getCreatedAt();

        UserResponse userResponse = new UserResponse( id, email, enabled, emailVerified, createdAt );

        return userResponse;
    }
}
