package com.test.rag.rag.controller;

import com.test.rag.rag.model.ChatSession;
import com.test.rag.rag.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ChatController.class)
@AutoConfigureMockMvc(addFilters = false)
public class ChatControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private ChatService chatService;

    @Test
    void createSession_returns200() throws Exception {
        ChatSession s = new ChatSession();
        s.setUserId("u1");
        s.setName("s1");
        when(chatService.createSession("u1","s1")).thenReturn(s);

        mockMvc.perform(post("/api/v1/chat/sessions")
                        .content("{\"userId\":\"u1\",\"name\":\"s1\"}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
