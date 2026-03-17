package com.kms.primeira_api.dto.mappers;

import com.kms.primeira_api.domain.User;
import com.kms.primeira_api.dto.UserRequestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserRequestMapper {

    UserRequestDto toDto(User user);

    User toEntity(UserRequestDto dto);
}
