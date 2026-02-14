package com.example.crud.usermanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO for user responses
 * Contains all user information EXCEPT password
 * Includes audit timestamps
 */
@Data
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String username;
    private Integer age;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}

