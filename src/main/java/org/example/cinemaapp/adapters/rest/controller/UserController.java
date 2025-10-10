package org.example.cinemaapp.adapters.rest.controller;

import lombok.RequiredArgsConstructor;
import org.example.cinemaapp.adapters.rest.dto.UserDto;
import org.example.cinemaapp.adapters.rest.mapper.UserMapperApi;
import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.usecase.UserUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable(name = "id") UUID userId) {
        System.out.println("UserController.geyById with id: " + userId + " called");
        Optional<User> user = userUseCase.findUserById(userId);
        if (user.isEmpty()) {
            System.out.println("User with id " + userId + " not found");
            return null;
        }
        return UserMapperApi.INSTANCE.userToUserDto(user.get());
    }

//    @PutMapping("/change-password")
//    public void updatePassword(Principal principal, @RequestBody ChangePasswordRequest request) {
//        userUseCase.updatePassword(principal.getName(), request.getNewPassword());
//    }

//    @GetMapping("/me")
//    public UserDto getLoggedUser(Principal principal) {
//        System.out.println("UserController.getLoggedUser called - principalId " + principal.getName());
//        Optional<User> userOptional = userUseCase.findUserByPrincipalId(principal.getName());
//        if (userOptional.isEmpty()) {
//            throw new UserNotFoundException("User not found for the given principal id!");
//        }
//        return UserMapperApi.INSTANCE.userToUserDto(userOptional.get());
//    }

    @PostMapping
    public UserDto createUser(@RequestBody UserDto userDto) {
        System.out.println("UserController.createUser called - " + userDto);

        User createdUser = userUseCase.createUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return UserMapperApi.INSTANCE.userToUserDto(createdUser);
    }

    @PostMapping("/register")
    public UserDto registerUser(@RequestBody UserDto userDto) {
        System.out.println("UserController.registerUser called - " + userDto);

        User createdUser = userUseCase.createUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return UserMapperApi.INSTANCE.userToUserDto(createdUser);
    }

    @PutMapping
    public UserDto updateUser(@RequestBody UserDto userDto) {
        System.out.println("UserController.updateUser called - " + userDto);

        User updatedUser = userUseCase.updateUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return UserMapperApi.INSTANCE.userToUserDto(updatedUser);
    }

    @DeleteMapping
    public void deleteUserById(@RequestParam UUID userId) {
        System.out.println("UserController.deleteUserById called for userId - " + userId);
        userUseCase.deleteUser(userId);
    }

    @GetMapping
    public List<UserDto> findAll() {
        System.out.println("UserController.findAll called");
        return UserMapperApi.INSTANCE.userListToUserDtoList(userUseCase.findAllUsers());
    }

}
