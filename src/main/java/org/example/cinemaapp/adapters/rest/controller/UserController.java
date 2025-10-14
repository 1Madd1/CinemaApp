package org.example.cinemaapp.adapters.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.example.cinemaapp.adapters.rest.dto.UserDto;
import org.example.cinemaapp.adapters.rest.mapper.UserMapperApi;
import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.usecase.UserUseCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;

    @Operation(summary = "A GET request that returns ResponseEntity<Page<User>> via given firstName and takes request params page, size, sortBy and ascending which are optional.")
    @GetMapping("/find-all-by-name")
    public ResponseEntity<Page<User>> findAllByFirstName(@Parameter(description = "used for finding an existing User that contains givens first name") @RequestParam String firstName,
                                                          @Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                          @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                          @Parameter(description = "in what field the page object needs to sort by (e.g. title, theme, status...)") @RequestParam(defaultValue = "id") String sortBy,
                                                          @Parameter(description = "an ascending order if true, descending order if false") @RequestParam(defaultValue = "true") boolean ascending) {
        System.out.println("UserController.findAllByName called with first name - " + firstName);
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return new ResponseEntity<>(userUseCase.findAllUsers(pageable), HttpStatus.OK);
    }

    @Operation(summary = "A GET request that returns ResponseEntity<User> via given email.")
    @GetMapping("/find-user-by-email")
    public ResponseEntity<User> findUserByEmail(@Parameter(description = "used for finding an existing User that contains givens email") @RequestParam String email) {
        System.out.println("UserController.findUserByEmail called with email -" + email);
        return new ResponseEntity<>(userUseCase.findUserByEmail(email), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a UserDto with a given id of an existing user.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<User> via given id.")
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@Parameter(description = "id of an existing User") @PathVariable(name = "id") UUID userId) {
        System.out.println("UserController.geyById with id: " + userId + " called");
        Optional<User> user = userUseCase.findUserById(userId);
        if (user.isEmpty()) {
            System.out.println("User with id " + userId + " not found");
            return null;
        }
        UserDto userDto = UserMapperApi.INSTANCE.userToUserDto(user.get());
        return userDto != null ? ResponseEntity.ok(userDto) : ResponseEntity.notFound().build();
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

    @ApiResponse(responseCode = "200", description = "Returns a UserDto after creating a new User via given UserDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<UserDto> after creating a new User via given UserDto as a request body.")
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Parameter(description = "a UserDto with all necessary information without an id") @RequestBody UserDto userDto) {
        System.out.println("UserController.createUser called - " + userDto);

        User createdUser = userUseCase.createUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return new ResponseEntity<>(UserMapperApi.INSTANCE.userToUserDto(createdUser), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a UserDto after user tries to register via given UserDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<UserDto> after user tries to register via given UserDto as a request body.")
    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Parameter(description = "a UserDto with all necessary information without an id") @RequestBody UserDto userDto) {
        System.out.println("UserController.registerUser called - " + userDto);

        User createdUser = userUseCase.createUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return new ResponseEntity<>(UserMapperApi.INSTANCE.userToUserDto(createdUser), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a UserDto after updating existing User via given UserDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDto.class))})
    @Operation(summary = "A PUT request that returns ResponseEntity<UserDto> after updating existing User via given UserDto as a request body.")
    @PutMapping
    public ResponseEntity<UserDto> updateUser(@Parameter(description = "a UserDto with all necessary information and with an id of an existing User") @RequestBody UserDto userDto) {
        System.out.println("UserController.updateUser called - " + userDto);

        User updatedUser = userUseCase.updateUser(UserMapperApi.INSTANCE.userDtoToUser(userDto));
        return new ResponseEntity<>(UserMapperApi.INSTANCE.userToUserDto(updatedUser), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with Http status OK if deleting a User with given id was successful.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A DELETE request that removes a User via given id of an existing User and returns OK if delete was successful.")
    @DeleteMapping
    public ResponseEntity<?> deleteUserById(@Parameter(description = "id of an existing User") @RequestParam UUID userId) {
        System.out.println("UserController.deleteUserById called for userId - " + userId);
        userUseCase.deleteUser(userId);
        return userUseCase.findUserById(userId).isEmpty() ? ResponseEntity.ok().build() : new ResponseEntity<>(HttpStatus.valueOf(409));
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all users that where searched based on given filters (page, size, sort by, ascending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<Page<UserDto>> and takes request params page, size, sortBy and ascending which are optional.")
    @GetMapping
    public ResponseEntity<Page<UserDto>> findAll(@Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                               @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                               @Parameter(description = "in what field the page object needs to sort by (e.g. title, theme, status...)") @RequestParam(defaultValue = "id") String sortBy,
                                               @Parameter(description = "an ascending order if true, descending order if false") @RequestParam(defaultValue = "true") boolean ascending) {
        System.out.println("UserController.findAll called");
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return new ResponseEntity<>(UserMapperApi.INSTANCE.userListToUserDtoList(userUseCase.findAllUsers()), HttpStatus.OK);
    }

}
