package com.example.crud.usermanagement.mapper;

import com.example.crud.usermanagement.dto.UserDTO;
import com.example.crud.usermanagement.entity.User;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

//    private final PasswordEncoder passwordEncoder;

//    public UserMapper(PasswordEncoder passwordEncoder) {
//        this.passwordEncoder = passwordEncoder;
//    }

    /**
     * Convert User entity to UserDTO
     * Note: Password is never included in DTO for security
     */
    public UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setAge(user.getAge());
        // Never include password in DTO for security

        return dto;
    }

    /**
     * Convert UserDTO to User entity (for creation)
     * Encodes password. Timestamps are handled by @PrePersist
     */
    public User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        // Don't set ID for new entities - let DB generate it
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setUsername(dto.getUsername());
        user.setAge(dto.getAge());

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(dto.getPassword());
        }
        // Encode password before saving
//        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
//            user.setPassword(passwordEncoder.encode(dto.getPassword()));
//        }

        // Timestamps will be set by @PrePersist in User entity
        return user;
    }

    /**
     * Update existing User entity from UserDTO
     * Does NOT update password (use separate method for that)
     * Timestamp is handled by @PreUpdate
     */
    public void updateEntityFromDto(UserDTO dto, User user) {
        if (dto == null || user == null) {
            return;
        }

        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }

        if (dto.getUsername() != null) {
            user.setUsername(dto.getUsername());
        }

        if (dto.getAge() != null) {
            user.setAge(dto.getAge());
        }

        // Timestamp will be updated by @PreUpdate in User entity
    }

    /**
     * Partial update - only updates non-null fields from DTO
     */
    public void partialUpdate(UserDTO dto, User user) {
        if (dto == null || user == null) {
            return;
        }

        if (dto.getName() != null && !dto.getName().isBlank()) {
            user.setName(dto.getName());
        }

        if (dto.getEmail() != null && !dto.getEmail().isBlank()) {
            user.setEmail(dto.getEmail());
        }

        if (dto.getUsername() != null && !dto.getUsername().isBlank()) {
            user.setUsername(dto.getUsername());
        }

        if (dto.getAge() != null) {
            user.setAge(dto.getAge());
        }

        // Timestamp will be updated by @PreUpdate in User entity
    }
}