
package com.furkanacademy.identity.entity;

import com.furkanacademy.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

import static lombok.AccessLevel.PROTECTED;

@Getter
@Entity
@Table(
    name = "user_profiles",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_user_profile_user",
            columnNames = "user_id"
        )
    }
)
@NoArgsConstructor(access = PROTECTED)
public class UserProfile extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "profile_image_url", length = 500)
    private String profileImageUrl;

    @Column(length = 1000)
    private String bio;

    @Column(length = 100)
    private String phoneNumber;

    @Column(length = 100)
    private String country;

    @Version
    private Long version;

    private UserProfile(
            UUID userId,
            String firstName,
            String lastName
    ) {
        this.userId = userId;
        this.firstName = normalizeRequired(firstName, "First name");
        this.lastName = normalizeRequired(lastName, "Last name");
    }

    public static UserProfile create(
            UUID userId,
            String firstName,
            String lastName
    ) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        return new UserProfile(userId, firstName, lastName);
    }

    public void updatePersonalInfo(
            String firstName,
            String lastName,
            String bio
    ) {
        this.firstName = normalizeRequired(firstName, "First name");
        this.lastName = normalizeRequired(lastName, "Last name");
        this.bio = bio;
    }

    public void updateContactInfo(
            String phoneNumber,
            String country
    ) {
        this.phoneNumber = phoneNumber;
        this.country = country;
    }

    public void updateProfileImage(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    private static String normalizeRequired(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }

        return value.trim();
    }
}
