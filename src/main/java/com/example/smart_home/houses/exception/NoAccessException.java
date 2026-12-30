package com.example.smart_home.houses.exception;

import com.example.smart_home.shared.error.ApiException;
import com.example.smart_home.shared.error.ErrorCode;

public class NoAccessException extends ApiException {
    public NoAccessException(String userId, String houseId) {
        super(ErrorCode.FORBIDDEN, "You don't have access to this house. Contact the owner for an invite if needed");
    }
}
