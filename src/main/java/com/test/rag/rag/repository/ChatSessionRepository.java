package com.test.rag.rag.repository;

import com.test.rag.rag.model.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChatSessionRepository extends JpaRepository<ChatSession, String> {
    List<ChatSession> findByUserId(String userId);
    ChatSession save(ChatSession session);
}
