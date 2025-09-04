package com.example.foodorder.exception;

import java.time.Instant;

public class ApiError {
    public final Instant timestamp = Instant.now();
    public final String message;
    public final String details;

    public ApiError(String message, String details) {
        this.message = message; this.details = details;
    }
}
