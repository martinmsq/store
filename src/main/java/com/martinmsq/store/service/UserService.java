package com.martinmsq.store.service;

import com.martinmsq.store.DTO.*;
import com.martinmsq.store.exceptions.AlreadyExistsRequestException;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Cart;
import com.martinmsq.store.models.Role;
import com.martinmsq.store.models.User;
import com.martinmsq.store.repo.CartRepository;
import com.martinmsq.store.repo.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        return  new UserDTO(
                user.getUsername(),
                user.getEmail()
        );
    }

    public UserDTO getUserByUsernameService(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        return new UserDTO(
                user.getUsername(),
                user.getEmail()
        );
    }

    public Page<UserDTO> getAllUsersService(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> usersPage = userRepository.findAll(pageable);
        return usersPage.map(user -> new UserDTO(
                user.getUsername(),
                user.getEmail()
        ));
    }

    @Transactional
    public UserDTO createUserService(UserRegisterDTO user) {
        if(userRepository.existsByUsername(user.getUsername())) {
            throw new AlreadyExistsRequestException("Username already exists.");
        }
        if(userRepository.existsByEmail(user.getEmail())) {
            throw new AlreadyExistsRequestException("Email already exists.");
        }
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
        User existingUser = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        if(userRepository.existsByEmail(existingUser.getEmail())) {
            throw new AlreadyExistsRequestException("Email already exists.");
        }
        existingUser.setEmail(newEmail.getEmail());
        userRepository.save(existingUser);
    }

    public void updateUserPasswordService(UUID id, UserPasswordDTO newPassword) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        if(passwordEncoder.matches(newPassword.getPassword(), existingUser.getPassword())) {
            throw new AlreadyExistsRequestException("Change the password.");
        }
        existingUser.setPassword(passwordEncoder.encode(newPassword.getPassword()));
        userRepository.save(existingUser);
    }

    public void deleteUserService(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
        user.setEnabled(false);
        userRepository.save(user);
    }

    // ADMIN SERVICES

    public UserAdminDTO getUserByIdAdminService(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));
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

    @Transactional
    public void updateUserAdminService(UUID id, UserAdminDTO user) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found."));

        if(!existingUser.getUsername().equals(user.getUsername()) && userRepository.existsByUsername(user.getUsername())) {
            throw new AlreadyExistsRequestException("Username already exists.");
        }
        if(!existingUser.getEmail().equals(user.getEmail()) && userRepository.existsByEmail(user.getEmail())) {
            throw new AlreadyExistsRequestException("Email already exists.");
        }
        if( !passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(Role.valueOf(user.getRole()));
        existingUser.setEnabled(user.getEnabled());
        userRepository.save(existingUser);
    }
}
