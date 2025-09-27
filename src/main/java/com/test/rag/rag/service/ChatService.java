package com.test.rag.rag.service;

import com.test.rag.rag.model.ChatMessage;
import com.test.rag.rag.model.ChatSession;
import com.test.rag.rag.repository.ChatMessageRepository;
import com.test.rag.rag.repository.ChatSessionRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ChatService {
    private final ChatSessionRepository sessionRepo;
    private final ChatMessageRepository messageRepo;

    public ChatService(ChatSessionRepository sessionRepo, ChatMessageRepository messageRepo) {
        this.sessionRepo = sessionRepo;
        this.messageRepo = messageRepo;
    }

    public ChatSession createSession(String userId, String name) {
        ChatSession s = new ChatSession();
        s.setUserId(userId);
        s.setName(name);
        return sessionRepo.save(s);
    }

    public Optional<ChatSession> renameSession(String sessionId, String newName) {
        return sessionRepo.findById(sessionId).map(s -> {
            s.setName(newName);
            return sessionRepo.save(s);
        });
    }

    public boolean markFavorite(String sessionId, boolean favorite) {
        return sessionRepo.findById(sessionId).map(s -> {
            s.setFavorite(favorite);
            sessionRepo.save(s);
            return true;
        }).orElse(false);
    }

    @Transactional
    public boolean deleteSession(String sessionId) {
        return sessionRepo.findById(sessionId).map(s -> {
            messageRepo.deleteBySession(s);
            sessionRepo.delete(s);
            return true;
        }).orElse(false);
    }

    public ChatMessage addMessage(String sessionId, String sender, String content, String contextJson) {
        ChatSession session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("session not found"));
        ChatMessage m = new ChatMessage();
        m.setSession(session);
        m.setSender(sender);
        m.setContent(content);
        m.setContextJson(contextJson);
        return messageRepo.save(m);
    }

    public Page<ChatMessage> getMessages(String sessionId, Pageable pageable) {
        ChatSession session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("session not found"));
        return messageRepo.findBySession(session, pageable);
    }
}
