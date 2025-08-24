package com.dio.kanbanboard.dto;

import java.time.OffsetDateTime;

public record CardDetailsDTO(Long id,
                             String title,
                             String description,
                             boolean isLocked,
                             OffsetDateTime LockedAt,
                             String lockReason,
                             int locksAmount,
                             Long columnID,
                             String columnName) {
}
