package com.example.smart_home.shared.error;

import lombok.Getter;

@Getter
public abstract class ApiException extends RuntimeException {
    private final ErrorCode code;

    protected ApiException(ErrorCode errorCode, String message) {
        super(message != null ? message : errorCode.defaultMessage());
        this.code = errorCode;
    }
    
}
