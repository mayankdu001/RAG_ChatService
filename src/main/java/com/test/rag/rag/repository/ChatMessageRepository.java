package com.test.rag.rag.repository;

import com.test.rag.rag.model.ChatMessage;
import com.test.rag.rag.model.ChatSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, String> {
    Page<ChatMessage> findBySession(ChatSession session, Pageable pageable);
    void deleteBySession(ChatSession session);
}