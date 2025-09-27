package com.test.rag.rag.controller;

import com.test.rag.rag.dto.AddMessageRequest;
import com.test.rag.rag.dto.CreateSessionRequest;
import com.test.rag.rag.model.ChatMessage;
import com.test.rag.rag.model.ChatSession;
import com.test.rag.rag.service.ChatService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/api/v1/chat")
@Tag(name = "Chat API", description = "Endpoints for managing chat sessions and messages")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/sessions")
    public ResponseEntity<ChatSession> createSession(@RequestBody CreateSessionRequest req) {
        ChatSession s = chatService.createSession(req.userId(), req.name());
        return ResponseEntity.ok(s);
    }

    @PostMapping("/sessions/{sessionId}/messages")
    public ResponseEntity<ChatMessage> addMessage(@PathVariable String sessionId,
                                                  @RequestBody AddMessageRequest req) {
        ChatMessage m = chatService.addMessage(sessionId, req.sender(), req.content(), req.contextJson());
        return ResponseEntity.ok(m);
    }

    @GetMapping("/sessions/{sessionId}/messages")
    public ResponseEntity<Page<ChatMessage>> getMessages(@PathVariable String sessionId,
                                                         @RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "50") int size) {
        Page<ChatMessage> messages = chatService.getMessages(sessionId, PageRequest.of(page, size));
        return ResponseEntity.ok(messages);
    }

    @PatchMapping("/sessions/{sessionId}/rename")
    public ResponseEntity<?> rename(@PathVariable String sessionId, @RequestBody Map<String,String> body) {
        String name = body.get("name");
        return chatService.renameSession(sessionId, name)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/sessions/{sessionId}/favorite")
    public ResponseEntity<?> favorite(@PathVariable String sessionId, @RequestParam boolean fav) {
        boolean ok = chatService.markFavorite(sessionId, fav);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/sessions/{sessionId}")
    public ResponseEntity<?> delete(@PathVariable String sessionId) {
        boolean ok = chatService.deleteSession(sessionId);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
