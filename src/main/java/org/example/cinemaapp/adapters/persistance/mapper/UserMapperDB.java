package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.UserDao;
import org.example.cinemaapp.core.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UserMapperDB {
    UserMapperDB INSTANCE = Mappers.getMapper(UserMapperDB.class);

    UserDao userToUserDao(User user);

    User userDaoToUser(UserDao userDao);

    List<UserDao> userListToUserDaoList(List<User> userList);

    List<User> userDaoListToUserList(List<UserDao> userDaoList);
}
