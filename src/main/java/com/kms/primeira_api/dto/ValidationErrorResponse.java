package com.kms.primeira_api.dto;

import java.time.Instant;
import java.util.Map;

public record ValidationErrorResponse (
    int status,
    String error,
    String message,
    String path,
    Instant timestamp,
    Map<String, String> fieldErrors
){}