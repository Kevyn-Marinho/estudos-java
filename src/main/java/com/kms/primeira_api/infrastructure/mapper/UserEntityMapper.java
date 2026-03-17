package com.kms.primeira_api.infrastructure.mapper;
import com.kms.primeira_api.domain.User;
import com.kms.primeira_api.infrastructure.entities.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {
    User toDto(UserEntity user);

    UserEntity toEntity(User dto);
}
