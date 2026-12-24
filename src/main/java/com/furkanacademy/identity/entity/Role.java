
package com.furkanacademy.identity.entity;

import com.furkanacademy.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PROTECTED;

@Getter
@Entity
@Table(name = "roles")
@NoArgsConstructor(access = PROTECTED)
public class Role extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private boolean enabled = true;

    @Version
    private Long version;

    private Role(String name, String description) {
        this.name = normalizeName(name);
        this.description = description;
    }

    public static Role create(String name, String description) {
        return new Role(name, description);
    }

    public void updateDetails(String name, String description) {
        this.name = normalizeName(name);
        this.description = description;
    }

    public void enable() {
        this.enabled = true;
    }

    public void disable() {
        this.enabled = false;
    }

    private static String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Role name cannot be blank");
        }

        return name.trim().toUpperCase();
    }
}
