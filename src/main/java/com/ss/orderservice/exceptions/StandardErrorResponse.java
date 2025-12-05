package com.ss.orderservice.exceptions;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Builder
@Data
public class StandardErrorResponse {
    private final String message;
    private final int status;
    private final String errorCode;
}
