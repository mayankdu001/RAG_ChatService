package com.test.rag.rag.dto;

import java.time.Instant;

public record MessageResponse(
        String id,
        String sender,
        String content,
        String contextJson,
        Instant createdAt
) {}
