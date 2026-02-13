package org.pushapp.mapper;

import org.pushapp.model.dto.UserDto;
import org.pushapp.model.entity.AppUser;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDto mapEntityToUserDto(AppUser entity) {
        UserDto userDto = new UserDto(entity.getName());
        userDto.setId(entity.getUserId());
        return userDto;
    }

    public AppUser mapDtoToEntity(UserDto userDto) {
        AppUser entity = new AppUser();
        entity.setUserId(userDto.getId());
        if (null != userDto.getName()) entity.setName(userDto.getName());
        return entity;
    }
}
