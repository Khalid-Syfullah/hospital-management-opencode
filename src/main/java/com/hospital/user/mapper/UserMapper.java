package com.hospital.user.mapper;

import com.hospital.user.dto.UserRequest;
import com.hospital.user.dto.UserResponse;
import com.hospital.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", constant = true)
    @Mapping(target = "locked", constant = false)
    @Mapping(target = "failedLoginAttempts", constant = 0)
    @Mapping(target = "role", expression = "java(User.Role.valueOf(request.getRole()))")
    User toEntity(UserRequest request);

    UserResponse toResponse(User user);
}