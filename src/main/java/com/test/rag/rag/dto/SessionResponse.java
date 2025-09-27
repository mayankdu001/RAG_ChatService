package com.test.rag.rag.dto;

import java.time.Instant;

public record SessionResponse(
        String id,
        String userId,
        String name,
        boolean favorite,
        Instant createdAt
) {}
