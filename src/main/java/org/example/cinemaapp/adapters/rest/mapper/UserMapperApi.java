package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.UserDto;
import org.example.cinemaapp.core.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UserMapperApi {

    UserMapperApi INSTANCE = Mappers.getMapper(UserMapperApi.class);

    UserDto userToUserDto(User user);

    User userDtoToUser(UserDto userDto);

    List<UserDto> userListToUserDtoList(List<User> userList);

    List<User> userDtoListToUserList(List<UserDto> userDtoList);
}
