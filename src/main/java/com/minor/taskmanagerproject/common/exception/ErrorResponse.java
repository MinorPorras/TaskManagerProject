package com.minor.taskmanagerproject.common.exception;

import java.util.List;

public record ErrorResponse(
        int statusCode,
        String error,
        List<ErrorField> details
) {
}
