package com.example.library.model.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class APIResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private final LocalDateTime timestamp = LocalDateTime.now();

    // Default constructor
    public APIResponse() {
    }

    // Constructor with parameters
    public APIResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
