package com.test.rag.rag.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "chat_session")
public class ChatSession {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column
    private String userId;

    @Column
    private String name;

    @Column
    private boolean favorite = false;

    @Column
    private Instant createdAt = Instant.now();
}
