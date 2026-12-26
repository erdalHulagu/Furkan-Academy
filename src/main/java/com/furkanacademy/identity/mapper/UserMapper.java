
package com.furkanacademy.identity.mapper;

import com.furkanacademy.identity.dto.user.UserResponse;
import com.furkanacademy.identity.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);

}
