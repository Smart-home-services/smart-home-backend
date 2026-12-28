package com.example.smart_home.shared.error;

import java.time.Instant;
import java.util.Map;

public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String error,
        ErrorCode code,
        String message,
        String path,
        Map<String, String> fieldErrors) {
    public static ApiErrorResponse of(
            ErrorCode code,
            String message,
            String path,
            Map<String, String> fieldErrors) {
        return new ApiErrorResponse(
                Instant.now(),
                code.status().value(),
                code.status().getReasonPhrase(),
                code,
                message,
                path,
                fieldErrors);
    }
}