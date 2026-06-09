package com.epam.campus.exception.handler;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(name = "ErrorResponse", description = "Standard API error payload")
public class ErrorResponse {
    @Schema(description = "Timestamp when the error occurred", example = "2026-04-17T10:30:00")
    private LocalDateTime timestamp;
    @Schema(description = "List of error details")
    private List<String> message;
    @Schema(description = "HTTP status code", example = "400")
    private int status;

    public ErrorResponse(LocalDateTime timestamp, List<String> message, int status) {
        this.timestamp = timestamp;
        this.message = message;
        this.status = status;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public List<String> getMessage() { return message; }
}

