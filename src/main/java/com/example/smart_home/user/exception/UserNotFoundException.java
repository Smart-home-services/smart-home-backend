package com.example.smart_home.user.exception;

import com.example.smart_home.shared.error.ApiException;
import com.example.smart_home.shared.error.ErrorCode;

public class UserNotFoundException extends ApiException {
    public UserNotFoundException(String userId) {
        super(ErrorCode.NOT_FOUND, "User not found with id: " + userId);
    }
}
