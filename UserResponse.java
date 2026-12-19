package com.example.usermanagement.dto;

import com.example.usermanagement.entity.User;
import java.time.LocalDateTime;

/** Outgoing JSON. Keeps the entity itself out of the API. */
public record UserResponse(Long id, String name, String email, String phone, Integer age, LocalDateTime createdAt) {

    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getAge(), u.getCreatedAt());
    }
}
