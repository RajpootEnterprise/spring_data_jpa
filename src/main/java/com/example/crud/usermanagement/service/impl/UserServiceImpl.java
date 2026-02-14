package com.example.crud.usermanagement.service.impl;

import com.example.crud.usermanagement.dto.UserDTO;
import com.example.crud.usermanagement.entity.User;
import com.example.crud.usermanagement.exception.UserAlreadyExistsException;
import com.example.crud.usermanagement.exception.UserNotFoundException;
import com.example.crud.usermanagement.mapper.UserMapper;
import com.example.crud.usermanagement.repository.UserRepository;
import com.example.crud.usermanagement.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository repository,
                           UserMapper userMapper) {
        this.repository = repository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        log.info("Creating user with email: {}", dto.getEmail());

        // Check if user already exists by email
        if (repository.existsByEmail(dto.getEmail())) {
            log.error("User with email {} already exists", dto.getEmail());
            throw new UserAlreadyExistsException("User with email " + dto.getEmail() + " already exists");
        }

        // Check if user already exists by username
        if (dto.getUsername() != null && repository.existsByUsername(dto.getUsername())) {
            log.error("User with username {} already exists", dto.getUsername());
            throw new UserAlreadyExistsException("User with username " + dto.getUsername() + " already exists");
        }

        User user = userMapper.toEntity(dto);
        User savedUser = repository.save(user);

        log.info("User created successfully with id: {}", savedUser.getId());
        return userMapper.toDTO(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        log.info("Fetching user with id: {}", id);

        User user = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", id);
                    return new UserNotFoundException(id);
                });

        log.info("User found with id: {}", id);
        return userMapper.toDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        log.info("Fetching all users");

        List<User> users = repository.findAll();

        log.info("Found {} users", users.size());
        return users.stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        log.info("Updating user with id: {}", id);

        User existingUser = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", id);
                    return new UserNotFoundException(id);
                });

        // Check if email is being changed and if new email already exists
        if (!existingUser.getEmail().equals(dto.getEmail()) &&
                repository.existsByEmail(dto.getEmail())) {
            log.error("Email {} is already in use by another user", dto.getEmail());
            throw new UserAlreadyExistsException("Email " + dto.getEmail() + " is already in use");
        }

        // Check if username is being changed and if new username already exists
        if (dto.getUsername() != null &&
                !existingUser.getUsername().equals(dto.getUsername()) &&
                repository.existsByUsername(dto.getUsername())) {
            log.error("Username {} is already in use by another user", dto.getUsername());
            throw new UserAlreadyExistsException("Username " + dto.getUsername() + " is already in use");
        }

        // Use mapper's update method instead of manual field setting
        userMapper.updateEntityFromDto(dto, existingUser);

        User updatedUser = repository.save(existingUser);

        log.info("User updated successfully with id: {}", id);
        return userMapper.toDTO(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);

        if (!repository.existsById(id)) {
            log.error("User not found with id: {}", id);
            throw new UserNotFoundException(id);
        }

        repository.deleteById(id);
        log.info("User deleted successfully with id: {}", id);
    }
}