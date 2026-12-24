
package com.furkanacademy.identity.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(

        @Email(message = "Invalid email format")
        @Size(max = 320)
        String email

) {};
