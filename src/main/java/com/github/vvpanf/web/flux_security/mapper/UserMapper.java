package com.github.vvpanf.web.flux_security.mapper;

import com.github.vvpanf.web.flux_security.dto.UserDto;
import com.github.vvpanf.web.flux_security.entity.UserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto map(UserEntity userEntity);

    @InheritInverseConfiguration
    UserEntity map(UserDto userDto);
}
