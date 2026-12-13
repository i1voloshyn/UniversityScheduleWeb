package dev.ivanvoloshyn.universityschedule.dto;

import java.time.LocalDateTime;

public record AuditDto(
        Long id,
        LocalDateTime timestamp,
        String userName,
        String userAction,
        String entityName,
        String message
) {}
