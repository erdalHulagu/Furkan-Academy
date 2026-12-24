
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
@Table(name = "permissions")
@NoArgsConstructor(access = PROTECTED)
public class Permission extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private boolean enabled = true;

    @Version
    private Long version;

    private Permission(
            String code,
            String name,
            String description
    ) {
        this.code = normalizeCode(code);
        this.name = name;
        this.description = description;
    }

    public static Permission create(
            String code,
            String name,
            String description
    ) {
        return new Permission(code, name, description);
    }

    public void updateDetails(
            String name,
            String description
    ) {
        this.name = name;
        this.description = description;
    }

    public void enable() {
        this.enabled = true;
    }

    public void disable() {
        this.enabled = false;
    }

    private static String normalizeCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(
                    "Permission code cannot be blank"
            );
        }

        return code.trim().toUpperCase();
    }
}
