package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.*;
import com.martinmsq.store.service.UserService;
import jakarta.validation.Valid;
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
    public ResponseEntity<UserDTO> getUserByIdController(@PathVariable String id) {
        UserDTO user = userService.getUserByIdService(UUID.fromString(id));
        return ResponseEntity.ok(user);
    }

    @GetMapping("/users/username/{username}")
    public ResponseEntity<UserDTO> getUserByUsernameController(@PathVariable String username) {
        UserDTO user = userService.getUserByUsernameService(username);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/users/all")
    public ResponseEntity<List<UserDTO>> getAllUsersController() {
        List<UserDTO> user = userService.getAllUsersService();
        return ResponseEntity.ok(user);
    }

    @PostMapping("/users/create")
    public ResponseEntity<UserDTO> createUserController(@Valid @RequestBody UserRegisterDTO user) {
        UserDTO createdUser = userService.createUserService(user);
        return ResponseEntity.ok(createdUser);
    }

    @PutMapping("/users/update/email/{id}")
    public ResponseEntity<String> updateUserController(@PathVariable String id, @Valid @RequestBody UserEmailDTO email){
        userService.updateUserEmailService(UUID.fromString(id), email);
        return ResponseEntity.ok("User email updated successfully");
    }

    @PutMapping("/users/update/password/{id}")
    public ResponseEntity<String> updateUserPasswordController(@PathVariable String id, @Valid @RequestBody UserPasswordDTO password){
        userService.updateUserPasswordService(UUID.fromString(id), password);
        return ResponseEntity.ok("User password updated successfully");
    }

    @DeleteMapping("/users/delete/{id}")
    public ResponseEntity<String> deleteUserController(@PathVariable String id) {
        userService.deleteUserService(UUID.fromString(id));
        return ResponseEntity.ok("User deleted successfully");
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/users/id/{id}")
    public ResponseEntity<UserAdminDTO> getUserByIdAdminController(@PathVariable String id) {
        UserAdminDTO user = userService.getUserByIdAdminService(UUID.fromString(id));
        return ResponseEntity.ok(user);
    }

    @GetMapping("/admin/users/enabled/{enabled}")
    public ResponseEntity<List<UserAdminDTO>> getUsersByEnabledController(@PathVariable Boolean enabled) {
        List<UserAdminDTO> user = userService.getUsersByEnabledService(enabled);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/admin/users/update/{id}")
    public ResponseEntity<String> updateUserAdminController(@PathVariable String id, @Valid @RequestBody UserAdminDTO user){
        userService.updateUserAdminService(UUID.fromString(id), user);
        return ResponseEntity.ok("User updated successfully");
    }

}
