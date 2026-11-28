package com.PayMoney.DTO.Request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ChatRequest {

    @NotEmpty(message = "Messages cannot be empty")
    @Size(max = 30, message = "Maximum 30 messages are allowed")
    @Valid
    private List<ChatMessageRequest> messages;

    public List<ChatMessageRequest> getMessages() {
        return messages;
    }

    public void setMessages(List<ChatMessageRequest> messages) {
        this.messages = messages;
    }

    public static class ChatMessageRequest {

        @NotNull(message = "Message role is required")
        private MessageRole role;

        @NotNull(message = "Message content is required")
        @Size(min = 1, max = 4000,
                message = "Message content must contain 1 to 4000 characters")
        private String content;

        public MessageRole getRole() {
            return role;
        }

        public void setRole(MessageRole role) {
            this.role = role;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    public enum MessageRole {
        USER,
        ASSISTANT
    }
}
