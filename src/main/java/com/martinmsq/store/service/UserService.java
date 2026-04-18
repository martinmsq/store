package com.martinmsq.store.service;

import com.martinmsq.store.DTO.*;
import com.martinmsq.store.models.Cart;
import com.martinmsq.store.models.Role;
import com.martinmsq.store.models.User;
import com.martinmsq.store.repo.CartRepository;
import com.martinmsq.store.repo.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, CartRepository cartRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.cartRepository = cartRepository;
    }

    //USER SERVICES

    public UserDTO getUserByIdService(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return  new UserDTO(
                user.getUsername(),
                user.getEmail()
        );
    }

    public UserDTO getUserByUsernameService(String username) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return new UserDTO(
                user.getUsername(),
                user.getEmail()
        );
    }

    public List<UserDTO> getAllUsersService() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> new UserDTO(
                        user.getUsername(),
                        user.getEmail()
                ))
                .toList();
    }

    public UserDTO createUserService(UserRegisterDTO user) {
        User newUser = new User();
        newUser.setId(null);
        newUser.setUsername(user.getUsername());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setRole(Role.USER);
        newUser.setEnabled(true);
        User savedUser = userRepository.save(newUser);

        Cart cart = new Cart();
        cart.setUser(savedUser);
        cart.setLastUpdated(LocalDateTime.now());
        cartRepository.save(cart);

        return new UserDTO(
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }

    public void updateUserEmailService(UUID id, UserEmailDTO newEmail) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setEmail(newEmail.getEmail());
        userRepository.save(existingUser);
    }

    public void updateUserPasswordService(UUID id, UserPasswordDTO newPassword) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setPassword(passwordEncoder.encode(newPassword.getPassword()));
        userRepository.save(existingUser);
    }

    public void deleteUserService(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    // ADMIN SERVICES

    public UserAdminDTO getUserByIdAdminService(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return new UserAdminDTO(
            user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getRole().name(),
                user.getEnabled()
        );
    }

    public List<UserAdminDTO> getUsersByEnabledService(Boolean enabled) {
        List<User> users = userRepository.findByEnabled(enabled);
        return users.stream()
                .map(user -> new UserAdminDTO(
                        user.getUsername(),
                        user.getEmail(),
                        user.getPassword(),
                        user.getRole().name(),
                        user.getEnabled()
                ))
                .toList();
    }

    public void updateUserAdminService(UUID id, UserAdminDTO user) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        existingUser.setRole(Role.valueOf(user.getRole()));
        existingUser.setEnabled(user.getEnabled());
        userRepository.save(existingUser);
    }
}
