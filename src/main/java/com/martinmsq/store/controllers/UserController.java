package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.*;
import com.martinmsq.store.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // USER ENDPOINTS

    @GetMapping("/users/id/{id}")
    public ResponseEntity<UserDTO> getUserByIdController(@PathVariable UUID id) {
        UserDTO user = userService.getUserByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping("/users/username/{username}")
    public ResponseEntity<UserDTO> getUserByUsernameController(@PathVariable String username) {
        UserDTO user = userService.getUserByUsernameService(username);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping("/users/all")
    public ResponseEntity<Page<UserDTO>> getAllUsersController(
            @PageableDefault(size = 5, sort = "username", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<UserDTO> users = userService.getAllUsersService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }

    @PostMapping("/users/create")
    public ResponseEntity<UserDTO> createUserController(@Valid @RequestBody UserRegisterDTO user) {
        UserDTO createdUser = userService.createUserService(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PutMapping("/users/update/email/{id}")
    public ResponseEntity<String> updateUserController(@PathVariable UUID id, @Valid @RequestBody UserEmailDTO email){
        userService.updateUserEmailService(id, email);
        return ResponseEntity.status(HttpStatus.OK).body("Email updated successfully.");
    }

    @PutMapping("/users/update/password/{id}")
    public ResponseEntity<String> updateUserPasswordController(@PathVariable UUID id, @Valid @RequestBody UserPasswordDTO password){
        userService.updateUserPasswordService(id, password);
        return ResponseEntity.status(HttpStatus.OK).body("Password updated successfully.");
    }

    @DeleteMapping("/users/delete/{id}")
    public ResponseEntity<String> deleteUserController(@PathVariable UUID id) {
        userService.deleteUserService(id);
        return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully.");
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/users/id/{id}")
    public ResponseEntity<UserAdminDTO> getUserByIdAdminController(@PathVariable UUID id) {
        UserAdminDTO user = userService.getUserByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping("/admin/users/enabled/{enabled}")
    public ResponseEntity<Page<UserAdminDTO>> getUsersByEnabledController(
            @PathVariable Boolean enabled,
            @PageableDefault(size = 5, sort = "username", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<UserAdminDTO> user = userService.getUsersByEnabledService(enabled, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @PutMapping("/admin/users/update/{id}")
    public ResponseEntity<String> updateUserAdminController(@PathVariable String id, @Valid @RequestBody UserAdminDTO user){
        userService.updateUserAdminService(UUID.fromString(id), user);
        return ResponseEntity.status(HttpStatus.OK).body("User updated successfully.");
    }

}
